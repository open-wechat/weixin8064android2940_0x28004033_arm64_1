package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.ExpressionConvertible;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.ResultColumnConvertible;
import com.tencent.wcdb.winq.StatementSelect;
import java.util.List;

/* loaded from: classes10.dex */
public class Select<T> extends ChainCall<StatementSelect> {
    private Field<T>[] fields;

    public Select(Handle handle, boolean z16, boolean z17) {
        super(handle, z16, z17);
        this.fields = null;
        this.statement = new StatementSelect();
    }

    private PreparedStatement prepareStatement() {
        return this.handle.preparedWithMainStatement(this.statement);
    }

    public List<T> allObjects() {
        return (List<T>) allObjects(Field.getBindClass(this.fields));
    }

    public T firstObject() {
        return (T) firstObject(Field.getBindClass(this.fields));
    }

    public Select<T> from(String str) {
        ((StatementSelect) this.statement).from(str);
        return this;
    }

    public Select<T> limit(long j16) {
        ((StatementSelect) this.statement).limit(j16);
        return this;
    }

    public Select<T> offset(long j16) {
        ((StatementSelect) this.statement).offset(j16);
        return this;
    }

    public Select<T> orderBy(OrderingTerm orderingTerm) {
        ((StatementSelect) this.statement).orderBy(orderingTerm);
        return this;
    }

    @SafeVarargs
    public final Select<T> select(Field<T>... fieldArr) {
        this.fields = fieldArr;
        ((StatementSelect) this.statement).select((ResultColumnConvertible[]) fieldArr);
        return this;
    }

    public Select<T> where(Expression expression) {
        ((StatementSelect) this.statement).where(expression);
        return this;
    }

    public <R extends T> List<R> allObjects(Class<R> cls) throws Throwable {
        PreparedStatement preparedStatementPrepareStatement;
        try {
            preparedStatementPrepareStatement = prepareStatement();
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPrepareStatement = null;
        }
        try {
            List<R> allObjects = preparedStatementPrepareStatement.getAllObjects(this.fields, cls);
            preparedStatementPrepareStatement.finalizeStatement();
            invalidateHandle();
            return allObjects;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPrepareStatement != null) {
                preparedStatementPrepareStatement.finalizeStatement();
            }
            invalidateHandle();
            throw th;
        }
    }

    public <R extends T> R firstObject(Class<R> cls) throws Throwable {
        PreparedStatement preparedStatementPrepareStatement;
        PreparedStatement preparedStatement = (R) null;
        try {
            preparedStatementPrepareStatement = prepareStatement();
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            preparedStatementPrepareStatement.step();
            Object obj = preparedStatement;
            if (!preparedStatementPrepareStatement.isDone()) {
                obj = (R) preparedStatementPrepareStatement.getOneObject(this.fields, cls);
            }
            preparedStatementPrepareStatement.finalizeStatement();
            invalidateHandle();
            return (R) obj;
        } catch (Throwable th7) {
            th = th7;
            preparedStatement = (R) preparedStatementPrepareStatement;
            if (preparedStatement != null) {
                preparedStatement.finalizeStatement();
            }
            invalidateHandle();
            throw th;
        }
    }

    public Select<T> limit(ExpressionConvertible expressionConvertible) {
        ((StatementSelect) this.statement).limit(expressionConvertible);
        return this;
    }

    public Select<T> offset(ExpressionConvertible expressionConvertible) {
        ((StatementSelect) this.statement).offset(expressionConvertible);
        return this;
    }

    public Select<T> orderBy(OrderingTerm... orderingTermArr) {
        ((StatementSelect) this.statement).orderBy(orderingTermArr);
        return this;
    }
}
