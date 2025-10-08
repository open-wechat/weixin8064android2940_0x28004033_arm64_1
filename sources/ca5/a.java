package ca5;

import android.os.CancellationSignal;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.BindParameter;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.Statement;
import com.tencent.wcdb.winq.StatementDelete;
import com.tencent.wcdb.winq.StatementUpdate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a */
    public static final e f21469a = new a$$a();

    public static void a(Handle handle, CancellationSignal cancellationSignal) {
        if (cancellationSignal == null) {
            return;
        }
        final Handle.CancellationSignal cancellationSignal2 = new Handle.CancellationSignal();
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: ca5.a$$b
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                cancellationSignal2.cancel();
            }
        });
        if (cancellationSignal.isCanceled()) {
            cancellationSignal2.cancel();
        }
        handle.attachCancellationSignal(cancellationSignal2);
    }

    public static void b(Object obj, Table table, String[] strArr) {
        List listD = d(strArr, table.getBinding().allBindingFields());
        Iterator it = listD.iterator();
        Expression expressionAnd = null;
        int i16 = 1;
        int i17 = 1;
        while (it.hasNext()) {
            int i18 = i17 + 1;
            Expression expressionEq = ((Field) it.next()).eq(new BindParameter(i17));
            expressionAnd = expressionAnd == null ? expressionEq : expressionAnd.and(expressionEq);
            i17 = i18;
        }
        StatementDelete statementDeleteWhere = new StatementDelete().deleteFrom(table.getTableName()).where(expressionAnd);
        Handle handle = table.getDatabase().getHandle(true);
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementDeleteWhere);
            Iterator it5 = listD.iterator();
            while (it5.hasNext()) {
                preparedStatementPreparedWithMainStatement.bindObject(obj, (Field) it5.next(), i16);
                i16++;
            }
            preparedStatementPreparedWithMainStatement.step();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.close();
        } catch (Throwable th6) {
            if (handle != null) {
                try {
                    handle.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static f c(Database database, Object obj, Object[] objArr, CancellationSignal cancellationSignal, e eVar) throws Throwable {
        Handle handle;
        int i16 = 0;
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        try {
            handle = database.getHandle(false);
        } catch (Throwable th6) {
            th = th6;
            handle = null;
        }
        try {
            a(handle, cancellationSignal);
            preparedStatementPreparedWithMainStatement = obj instanceof Statement ? handle.preparedWithMainStatement((Statement) obj) : handle.preparedWithMainStatement(obj.toString());
            if (objArr != null) {
                while (i16 < objArr.length) {
                    Value value = new Value(objArr[i16]);
                    i16++;
                    preparedStatementPreparedWithMainStatement.bindValue(value, i16);
                }
            }
            return new f(handle, preparedStatementPreparedWithMainStatement, eVar);
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public static List d(String[] strArr, Field[] fieldArr) {
        int i16 = 0;
        if (strArr.length == 0) {
            int length = fieldArr.length;
            while (i16 < length) {
                Field field = fieldArr[i16];
                if (field.isPrimaryKey()) {
                    return Collections.singletonList(field);
                }
                i16++;
            }
            throw new AssertionError("No primary key defined");
        }
        List listAsList = Arrays.asList(strArr);
        ArrayList arrayList = new ArrayList(strArr.length);
        int length2 = fieldArr.length;
        while (i16 < length2) {
            Field field2 = fieldArr[i16];
            if (listAsList.contains(field2.getName())) {
                arrayList.add(field2);
            }
            i16++;
        }
        return arrayList;
    }

    public static com.tencent.mm.protobuf.f e(byte[] bArr, Class cls) {
        try {
            return ((com.tencent.mm.protobuf.f) cls.newInstance()).parseFrom(bArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.WCDBHelper", e16, "Cannot parse protobuf", new Object[0]);
            return null;
        }
    }

    public static byte[] f(com.tencent.mm.protobuf.f fVar) {
        try {
            return fVar.toByteArray();
        } catch (Exception e16) {
            m2.n("MicroMsg.WCDBHelper", e16, "Cannot serialize protobuf", new Object[0]);
            return null;
        }
    }

    public static void g(Object obj, Table table, String[] strArr) {
        Field[] fieldArrAllBindingFields = table.getBinding().allBindingFields();
        int length = fieldArrAllBindingFields.length + 1;
        List listD = d(strArr, fieldArrAllBindingFields);
        Iterator it = listD.iterator();
        Expression expression = null;
        while (it.hasNext()) {
            int i16 = length + 1;
            Expression expressionEq = ((Field) it.next()).eq(new BindParameter(length));
            if (expression != null) {
                expressionEq = expression.and(expressionEq);
            }
            expression = expressionEq;
            length = i16;
        }
        StatementUpdate statementUpdateWhere = new StatementUpdate().update(table.getTableName()).setColumnsToBindParameters(fieldArrAllBindingFields).where(expression);
        Handle handle = table.getDatabase().getHandle(true);
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementUpdateWhere);
            preparedStatementPreparedWithMainStatement.bindObject((PreparedStatement) obj, (Field<PreparedStatement>[]) fieldArrAllBindingFields);
            int length2 = fieldArrAllBindingFields.length + 1;
            Iterator it5 = listD.iterator();
            while (it5.hasNext()) {
                preparedStatementPreparedWithMainStatement.bindObject(obj, (Field) it5.next(), length2);
                length2++;
            }
            preparedStatementPreparedWithMainStatement.step();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.close();
        } catch (Throwable th6) {
            if (handle != null) {
                try {
                    handle.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }
}
