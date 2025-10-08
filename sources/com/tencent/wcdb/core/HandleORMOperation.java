package com.tencent.wcdb.core;

import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.chaincall.Delete;
import com.tencent.wcdb.chaincall.Insert;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.chaincall.Update;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.StatementDropIndex;
import com.tencent.wcdb.winq.StatementDropTable;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class HandleORMOperation extends HandleOperation {
    public <T> void createTable(String str, TableBinding<T> tableBinding) {
        Handle handle = getHandle(true);
        try {
            if (!tableBinding.baseBinding().createTable(str, handle)) {
                throw handle.createException();
            }
        } finally {
            if (autoInvalidateHandle() && handle != null) {
                handle.invalidate();
            }
        }
    }

    public <T> void createVirtualTable(String str, TableBinding<T> tableBinding) {
        Handle handle = getHandle(true);
        try {
            if (!tableBinding.baseBinding().createVirtualTable(str, handle)) {
                throw handle.createException();
            }
        } finally {
            if (autoInvalidateHandle() && handle != null) {
                handle.invalidate();
            }
        }
    }

    public void deleteObjects(String str) {
        prepareDelete().fromTable(str).execute();
    }

    public void dropIndex(String str) {
        execute(new StatementDropIndex().dropIndex(str).ifExist());
    }

    public void dropTable(String str) {
        execute(new StatementDropTable().dropTable(str).ifExist());
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str) {
        return prepareSelect().select(fieldArr).from(str).allObjects();
    }

    public abstract Database getDatabase();

    public <T> T getFirstObject(Field<T>[] fieldArr, String str) {
        return prepareSelect().select(fieldArr).from(str).firstObject();
    }

    public <T> Table<T> getTable(String str, TableBinding<T> tableBinding) {
        return new Table<>(str, tableBinding, getDatabase());
    }

    public <T> void insertObject(T t16, Field<T>[] fieldArr, String str) {
        prepareInsert().intoTable(str).value(t16).onFields(fieldArr).execute();
    }

    public <T> void insertObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        prepareInsert().intoTable(str).values(collection).onFields(fieldArr).execute();
    }

    public <T> void insertOrIgnoreObject(T t16, Field<T>[] fieldArr, String str) {
        prepareInsert().orIgnore().intoTable(str).value(t16).onFields(fieldArr).execute();
    }

    public <T> void insertOrIgnoreObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        prepareInsert().orIgnore().intoTable(str).values(collection).onFields(fieldArr).execute();
    }

    public <T> void insertOrReplaceObject(T t16, Field<T>[] fieldArr, String str) {
        prepareInsert().orReplace().intoTable(str).value(t16).onFields(fieldArr).execute();
    }

    public <T> void insertOrReplaceObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        prepareInsert().orReplace().intoTable(str).values(collection).onFields(fieldArr).execute();
    }

    public Delete prepareDelete() {
        return new Delete(getHandle(true), false, autoInvalidateHandle());
    }

    public <T> Insert<T> prepareInsert() {
        return new Insert<>(getHandle(true), false, autoInvalidateHandle());
    }

    public <T> Select<T> prepareSelect() {
        return new Select<>(getHandle(false), false, autoInvalidateHandle());
    }

    public <T> Update<T> prepareUpdate() {
        return new Update<>(getHandle(true), false, autoInvalidateHandle());
    }

    public boolean tableExist(String str) {
        Handle handle = getHandle(false);
        int iTableExist = Handle.tableExist(handle.getCppHandle(), str);
        WCDBException wCDBExceptionCreateException = iTableExist > 1 ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException == null) {
            return iTableExist == 1;
        }
        throw wCDBExceptionCreateException;
    }

    public <T> void updateObject(T t16, Field<T> field, String str) {
        prepareUpdate().table(str).set(field).toObject(t16).execute();
    }

    public void deleteObjects(String str, Expression expression) {
        prepareDelete().fromTable(str).where(expression).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T> field, String str, Expression expression) {
        prepareUpdate().table(str).set(field).toObject(t16).where(expression).execute();
    }

    public void deleteObjects(String str, Expression expression, OrderingTerm orderingTerm, long j16) {
        prepareDelete().fromTable(str).where(expression).orderBy(orderingTerm).limit(j16).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression) {
        return prepareSelect().select(fieldArr).from(str).where(expression).allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression) {
        return prepareSelect().select(fieldArr).from(str).where(expression).firstObject();
    }

    public <T> void updateObject(T t16, Field<T> field, String str, Expression expression, OrderingTerm orderingTerm, long j16) {
        prepareUpdate().table(str).set(field).toObject(t16).where(expression).orderBy(orderingTerm).limit(j16).execute();
    }

    public void deleteObjects(String str, Expression expression, OrderingTerm orderingTerm, long j16, long j17) {
        prepareDelete().fromTable(str).where(expression).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).where(expression).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).where(expression).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T> field, String str, Expression expression, OrderingTerm orderingTerm, long j16, long j17) {
        prepareUpdate().table(str).set(field).toObject(t16).where(expression).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public void deleteObjects(String str, OrderingTerm orderingTerm, long j16) {
        prepareDelete().fromTable(str).orderBy(orderingTerm).limit(j16).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).firstObject();
    }

    public <T> void updateObject(T t16, Field<T> field, String str, OrderingTerm orderingTerm, long j16) {
        prepareUpdate().table(str).set(field).toObject(t16).orderBy(orderingTerm).limit(j16).execute();
    }

    public void deleteObjects(String str, OrderingTerm orderingTerm, long j16, long j17) {
        prepareDelete().fromTable(str).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T> field, String str, OrderingTerm orderingTerm, long j16, long j17) {
        prepareUpdate().table(str).set(field).toObject(t16).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(j16).allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(1L).offset(j16).firstObject();
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(j16).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(1L).offset(j16).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str, Expression expression) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).where(expression).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16, long j17) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(j16).offset(j17).allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).firstObject();
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).where(expression).orderBy(orderingTerm).limit(j16).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16, long j17, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).where(expression).orderBy(orderingTerm).limit(j16).offset(j17).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j16, long j17) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).where(expression).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(1L).offset(j16).firstObject();
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).orderBy(orderingTerm).limit(j16).execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16, Class<R> cls) {
        return (R) prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(1L).offset(j16).firstObject(cls);
    }

    public <T> void updateObject(T t16, Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16, long j17) {
        prepareUpdate().table(str).set(fieldArr).toObject(t16).orderBy(orderingTerm).limit(j16).offset(j17).execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(j16).allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(j16).allObjects(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16, long j17) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(j16).offset(j17).allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j16, long j17, Class<R> cls) {
        return prepareSelect().select(fieldArr).from(str).orderBy(orderingTerm).limit(j16).offset(j17).allObjects(cls);
    }
}
