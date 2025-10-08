package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import gl.d4;

/* loaded from: classes10.dex */
public class g implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209643a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f209644b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209645c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209646d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209647e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f209648f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f209649g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f209650h;

    static {
        Binding binding = new Binding();
        f209643a = binding;
        g gVar = new g();
        f209644b = gVar;
        Field field = new Field(d4.COL_LOCALID, gVar, 1, false, true);
        f209645c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("content", gVar, 2, false, false);
        f209646d = field2;
        ColumnType columnType2 = ColumnType.Text;
        binding.addColumnDef(new ColumnDef(field2, columnType2));
        binding.addIndex("FavSearchInfo_Content_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field2));
        Field field3 = new Field("tagContent", gVar, 3, false, false);
        f209647e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType2));
        binding.addIndex("FavSearchInfo_TagContent_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field3));
        Field field4 = new Field("time", gVar, 4, false, false);
        f209648f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field("type", gVar, 5, false, false);
        f209649g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field field6 = new Field("subtype", gVar, 6, false, false);
        f209650h = field6;
        ColumnDef columnDef2 = new ColumnDef(field6, columnType);
        columnDef2.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef2);
        binding.addIndex("FavSearchInfo_TagContent_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field6));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209645c, f209646d, f209647e, f209648f, f209649g, f209650h};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209643a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        r rVar = (r) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(rVar.f209730a, i16);
                break;
            case 2:
                String str = rVar.f209731b;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 3:
                String str2 = rVar.f209732c;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 4:
                preparedStatement.bindInteger(rVar.f209733d, i16);
                break;
            case 5:
                preparedStatement.bindInteger(rVar.f209734e, i16);
                break;
            case 6:
                preparedStatement.bindInteger(rVar.f209735f, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return r.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        r rVar = (r) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    rVar.f209730a = preparedStatement.getLong(i16);
                    break;
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        rVar.f209731b = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        rVar.f209732c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    rVar.f209733d = preparedStatement.getLong(i16);
                    break;
                case 5:
                    rVar.f209734e = preparedStatement.getInt(i16);
                    break;
                case 6:
                    rVar.f209735f = preparedStatement.getInt(i16);
                    break;
            }
            i16++;
        }
        return rVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
