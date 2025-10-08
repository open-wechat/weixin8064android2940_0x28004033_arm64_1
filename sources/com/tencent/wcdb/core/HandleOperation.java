package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.ConflictAction;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.ResultColumnConvertible;
import com.tencent.wcdb.winq.Statement;
import com.tencent.wcdb.winq.StatementDelete;
import com.tencent.wcdb.winq.StatementInsert;
import com.tencent.wcdb.winq.StatementSelect;
import com.tencent.wcdb.winq.StatementUpdate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class HandleOperation extends CppObject {

    /* renamed from: com.tencent.wcdb.core.HandleOperation$1 */
    public class AnonymousClass1 implements Transaction {
        final /* synthetic */ StatementInsert val$insert;
        final /* synthetic */ Collection val$rows;

        public AnonymousClass1(Collection collection, StatementInsert statementInsert) {
            collection = collection;
            statementInsert = statementInsert;
        }

        @Override // com.tencent.wcdb.core.Transaction
        public boolean insideTransaction(Handle handle) {
            HandleOperation.this.insertRows((Collection<Value[]>) collection, statementInsert, handle);
            return true;
        }
    }

    public abstract boolean autoInvalidateHandle();

    public void beginTransaction() {
        Handle handle = getHandle(true);
        WCDBException wCDBExceptionCreateException = !Handle.beginTransaction(handle.getCppHandle()) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public void commitTransaction() {
        Handle handle = getHandle(true);
        WCDBException wCDBExceptionCreateException = !Handle.commitTransaction(handle.getCppHandle()) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public void deleteValue(String str) {
        deleteValue(new StatementDelete().deleteFrom(str));
    }

    public void execute(Statement statement) {
        Handle handle = getHandle(statement.isWriteStatement());
        WCDBException wCDBExceptionCreateException = !Handle.execute(handle.getCppHandle(), CppObject.get((CppObject) statement)) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str));
    }

    public List<Value[]> getAllRowsFromSQL(String str) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return multiRows;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Value[]> getAllRowsFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return multiRows;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public abstract Handle getHandle(boolean z16);

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<byte[]> getOneColumnBLOBFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<byte[]> oneColumnBLOB = preparedStatementPreparedWithMainStatement.getOneColumnBLOB();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnBLOB;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<Double> getOneColumnDoubleFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Double> oneColumnDouble = preparedStatementPreparedWithMainStatement.getOneColumnDouble();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnDouble;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<Float> getOneColumnFloatFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Float> oneColumnFloat = preparedStatementPreparedWithMainStatement.getOneColumnFloat();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnFloat;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Value> getOneColumnFromSQL(String str) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumn;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Value> getOneColumnFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumn;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<Integer> getOneColumnIntFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Integer> oneColumnInt = preparedStatementPreparedWithMainStatement.getOneColumnInt();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnInt;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<Long> getOneColumnLongFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Long> oneColumnLong = preparedStatementPreparedWithMainStatement.getOneColumnLong();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnLong;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public List<String> getOneColumnStringFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<String> oneColumnString = preparedStatementPreparedWithMainStatement.getOneColumnString();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneColumnString;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str));
    }

    public Value[] getOneRowFromSQL(String str) throws Throwable {
        Throwable th6;
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
        } catch (Throwable th7) {
            th6 = th7;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            preparedStatementPreparedWithMainStatement.step();
            Value[] oneRow = preparedStatementPreparedWithMainStatement.isDone() ? null : preparedStatementPreparedWithMainStatement.getOneRow();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneRow;
        } catch (Throwable th8) {
            th6 = th8;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th6;
        }
    }

    public Value[] getOneRowFromStatement(Statement statement) throws Throwable {
        Throwable th6;
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th7) {
            th6 = th7;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            preparedStatementPreparedWithMainStatement.step();
            Value[] oneRow = preparedStatementPreparedWithMainStatement.isDone() ? null : preparedStatementPreparedWithMainStatement.getOneRow();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return oneRow;
        } catch (Throwable th8) {
            th6 = th8;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th6;
        }
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str));
    }

    public Value getValueFromSQL(String str) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        PreparedStatement preparedStatement = null;
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            preparedStatementPreparedWithMainStatement.step();
            Value value = preparedStatementPreparedWithMainStatement.isDone() ? null : preparedStatementPreparedWithMainStatement.getValue(0);
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return value;
        } catch (Throwable th7) {
            th = th7;
            preparedStatement = preparedStatementPreparedWithMainStatement;
            if (preparedStatement != null) {
                preparedStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public Value getValueFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        PreparedStatement preparedStatement = null;
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            preparedStatementPreparedWithMainStatement.step();
            Value value = preparedStatementPreparedWithMainStatement.isDone() ? null : preparedStatementPreparedWithMainStatement.getValue(0);
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return value;
        } catch (Throwable th7) {
            th = th7;
            preparedStatement = preparedStatementPreparedWithMainStatement;
            if (preparedStatement != null) {
                preparedStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public void insertOrIgnoreRow(Value[] valueArr, Column[] columnArr, String str) {
        insertOrIgnoreRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertOrIgnoreRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.Ignore);
    }

    public void insertOrReplaceRow(Value[] valueArr, Column[] columnArr, String str) {
        insertOrReplaceRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertOrReplaceRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.Replace);
    }

    public void insertRow(Value[] valueArr, Column[] columnArr, String str) {
        insertRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.None);
    }

    public boolean isInTransaction() throws Throwable {
        Handle handle;
        try {
            handle = getHandle(false);
        } catch (Throwable th6) {
            th = th6;
            handle = null;
        }
        try {
            boolean zIsInTransaction = Handle.isInTransaction(handle.getCppHandle());
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return zIsInTransaction;
        } catch (Throwable th7) {
            th = th7;
            if (handle != null && autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public void rollbackTransaction() {
        Handle handle = getHandle(true);
        Handle.rollbackTransaction(handle.getCppHandle());
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
    }

    public void runPausableTransaction(PausableTransaction pausableTransaction) {
        Handle handle = getHandle(true);
        WCDBException wCDBExceptionCreateException = !handle.runPausableTransaction(handle.getCppHandle(), pausableTransaction) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public void runTransaction(Transaction transaction) {
        Handle handle = getHandle(true);
        WCDBException wCDBExceptionCreateException = !handle.runTransaction(handle.getCppHandle(), transaction) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr));
    }

    public void updateValue(int i16, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str);
    }

    private void insertRows(Collection<Value[]> collection, Column[] columnArr, String str, ConflictAction conflictAction) {
        StatementInsert statementInsertValuesWithBindParameters = new StatementInsert().insertInto(str).columns(columnArr).valuesWithBindParameters(columnArr.length);
        if (conflictAction == ConflictAction.Replace) {
            statementInsertValuesWithBindParameters.orReplace();
        } else if (conflictAction == ConflictAction.Ignore) {
            statementInsertValuesWithBindParameters.orIgnore();
        }
        Handle handle = getHandle(true);
        try {
            if (collection.size() > 1) {
                handle.runTransaction(new Transaction() { // from class: com.tencent.wcdb.core.HandleOperation.1
                    final /* synthetic */ StatementInsert val$insert;
                    final /* synthetic */ Collection val$rows;

                    public AnonymousClass1(Collection collection2, StatementInsert statementInsertValuesWithBindParameters2) {
                        collection = collection2;
                        statementInsert = statementInsertValuesWithBindParameters2;
                    }

                    @Override // com.tencent.wcdb.core.Transaction
                    public boolean insideTransaction(Handle handle2) {
                        HandleOperation.this.insertRows((Collection<Value[]>) collection, statementInsert, handle2);
                        return true;
                    }
                });
            } else {
                insertRows(collection2, statementInsertValuesWithBindParameters2, handle);
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression));
    }

    public void updateValue(int i16, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str, expression);
    }

    public void deleteValue(String str, Expression expression) {
        deleteValue(new StatementDelete().deleteFrom(str).where(expression));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression).orderBy(orderingTerm));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr).where(expression));
    }

    public void updateValue(int i16, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i17) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str, expression, orderingTerm, i17);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public void updateValue(int i16, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i17, int i18) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str, expression, orderingTerm, i17, i18);
    }

    public void deleteValue(String str, Expression expression, OrderingTerm orderingTerm, int i16) {
        deleteValue(new StatementDelete().deleteFrom(str).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).orderBy(orderingTerm));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public void updateValue(int i16, Column column, String str, OrderingTerm orderingTerm, int i17) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str, orderingTerm, i17);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).orderBy(orderingTerm));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i16) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public void updateValue(int i16, Column column, String str, OrderingTerm orderingTerm, int i17, int i18) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, str, orderingTerm, i17, i18);
    }

    public void deleteValue(String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        deleteValue(new StatementDelete().deleteFrom(str).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void execute(String str) {
        Handle handle = getHandle(false);
        WCDBException wCDBExceptionCreateException = !Handle.executeSQL(handle.getCppHandle(), str) ? handle.createException() : null;
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException != null) {
            throw wCDBExceptionCreateException;
        }
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i16) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(long j16, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, str);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(double d16, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, str, expression);
    }

    public void deleteValue(String str, OrderingTerm orderingTerm, int i16) {
        deleteValue(new StatementDelete().deleteFrom(str).orderBy(orderingTerm).limit(i16));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr).orderBy(orderingTerm).limit(i16));
    }

    public void updateValue(double d16, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, str, expression, orderingTerm, i16);
    }

    public void updateValue(double d16, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, str, expression, orderingTerm, i16, i17);
    }

    public void deleteValue(String str, OrderingTerm orderingTerm, int i16, int i17) {
        deleteValue(new StatementDelete().deleteFrom(str).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(str).setColumnsToBindParameters(columnArr).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(double d16, Column column, String str, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, str, orderingTerm, i16);
    }

    public void updateValue(double d16, Column column, String str, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, str, orderingTerm, i16, i17);
    }

    private void deleteValue(StatementDelete statementDelete) {
        Handle handle = getHandle(true);
        try {
            handle.execute(statementDelete);
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    private void updateRow(Value[] valueArr, StatementUpdate statementUpdate) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(true);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementUpdate);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            preparedStatementPreparedWithMainStatement.bindRow(valueArr);
            preparedStatementPreparedWithMainStatement.step();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public void updateValue(String str, Column column, String str2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2);
    }

    public void updateValue(String str, Column column, String str2, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression);
    }

    public void updateValue(String str, Column column, String str2, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression, orderingTerm, i16);
    }

    public void insertRows(Collection<Value[]> collection, StatementInsert statementInsert, Handle handle) {
        PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementInsert);
        for (Value[] valueArr : collection) {
            preparedStatementPreparedWithMainStatement.reset();
            preparedStatementPreparedWithMainStatement.bindRow(valueArr);
            preparedStatementPreparedWithMainStatement.step();
        }
        preparedStatementPreparedWithMainStatement.finalizeStatement();
    }

    public void updateValue(String str, Column column, String str2, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression, orderingTerm, i16, i17);
    }

    public void updateValue(String str, Column column, String str2, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, orderingTerm, i16);
    }

    public void updateValue(String str, Column column, String str2, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, orderingTerm, i16, i17);
    }

    public void updateValue(byte[] bArr, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression, orderingTerm, i16);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression, orderingTerm, i16, i17);
    }

    public void updateValue(byte[] bArr, Column column, String str, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, orderingTerm, i16);
    }

    public void updateValue(byte[] bArr, Column column, String str, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, orderingTerm, i16, i17);
    }

    public void updateValue(Value value, Column column, String str) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str);
    }

    public void updateValue(Value value, Column column, String str, Expression expression) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, expression);
    }

    public void updateValue(Value value, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, expression, orderingTerm, i16);
    }

    public void updateValue(Value value, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, str, expression, orderingTerm, i16, i17);
    }

    public void updateValue(Value value, Column column, String str, OrderingTerm orderingTerm, int i16) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, orderingTerm, i16);
    }

    public void updateValue(Value value, Column column, String str, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, str, orderingTerm, i16, i17);
    }
}
