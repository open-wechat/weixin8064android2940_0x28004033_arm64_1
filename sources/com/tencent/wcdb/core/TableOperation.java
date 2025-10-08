package com.tencent.wcdb.core;

import com.tencent.wcdb.base.Value;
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
public class TableOperation {
    String tableName = null;
    Database database = null;

    public void deleteValue() {
        deleteValue(new StatementDelete().deleteFrom(this.tableName));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName));
    }

    public List<Value[]> getAllRowsFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return multiRows;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public Database getDatabase() {
        return this.database;
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<byte[]> getOneColumnBLOBFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<byte[]> oneColumnBLOB = preparedStatementPreparedWithMainStatement.getOneColumnBLOB();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnBLOB;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<Double> getOneColumnDoubleFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Double> oneColumnDouble = preparedStatementPreparedWithMainStatement.getOneColumnDouble();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnDouble;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<Float> getOneColumnFloatFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Float> oneColumnFloat = preparedStatementPreparedWithMainStatement.getOneColumnFloat();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnFloat;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<Value> getOneColumnFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumn;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<Integer> getOneColumnIntFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Integer> oneColumnInt = preparedStatementPreparedWithMainStatement.getOneColumnInt();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnInt;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<Long> getOneColumnLongFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<Long> oneColumnLong = preparedStatementPreparedWithMainStatement.getOneColumnLong();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnLong;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public List<String> getOneColumnStringFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
        } catch (Throwable th6) {
            th = th6;
            preparedStatementPreparedWithMainStatement = null;
        }
        try {
            List<String> oneColumnString = preparedStatementPreparedWithMainStatement.getOneColumnString();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return oneColumnString;
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName));
    }

    public Value[] getOneRowFromStatement(Statement statement) throws Throwable {
        Throwable th6;
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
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
            handle.invalidate();
            return oneRow;
        } catch (Throwable th8) {
            th6 = th8;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th6;
        }
    }

    public String getTableName() {
        return this.tableName;
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName));
    }

    public Value getValueFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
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
            handle.invalidate();
            return value;
        } catch (Throwable th7) {
            th = th7;
            preparedStatement = preparedStatementPreparedWithMainStatement;
            if (preparedStatement != null) {
                preparedStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public void insertOrIgnoreRow(Value[] valueArr, Column[] columnArr) {
        insertOrIgnoreRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertOrIgnoreRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.Ignore);
    }

    public void insertOrReplaceRow(Value[] valueArr, Column[] columnArr) {
        insertOrReplaceRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertOrReplaceRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.Replace);
    }

    public void insertRow(Value[] valueArr, Column[] columnArr) {
        insertRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.None);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr));
    }

    public void updateValue(int i16, Column column) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column});
    }

    private void insertRows(final Collection<Value[]> collection, Column[] columnArr, ConflictAction conflictAction) {
        final StatementInsert statementInsertValuesWithBindParameters = new StatementInsert().insertInto(this.tableName).columns(columnArr).valuesWithBindParameters(columnArr.length);
        if (conflictAction == ConflictAction.Replace) {
            statementInsertValuesWithBindParameters.orReplace();
        } else if (conflictAction == ConflictAction.Ignore) {
            statementInsertValuesWithBindParameters.orIgnore();
        }
        Handle handle = this.database.getHandle(true);
        try {
            if (collection.size() > 1) {
                handle.runTransaction(new Transaction() { // from class: com.tencent.wcdb.core.TableOperation.1
                    @Override // com.tencent.wcdb.core.Transaction
                    public boolean insideTransaction(Handle handle2) {
                        TableOperation.this.insertRows((Collection<Value[]>) collection, statementInsertValuesWithBindParameters, handle2);
                        return true;
                    }
                });
            } else {
                insertRows(collection, statementInsertValuesWithBindParameters, handle);
            }
        } finally {
            handle.invalidate();
        }
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression));
    }

    public void updateValue(int i16, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, expression);
    }

    public void deleteValue(Expression expression) {
        deleteValue(new StatementDelete().deleteFrom(this.tableName).where(expression));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr).where(expression));
    }

    public void updateValue(int i16, Column column, Expression expression, OrderingTerm orderingTerm, int i17) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, expression, orderingTerm, i17);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public void updateValue(int i16, Column column, Expression expression, OrderingTerm orderingTerm, int i17, int i18) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, expression, orderingTerm, i17, i18);
    }

    public void deleteValue(Expression expression, OrderingTerm orderingTerm, int i16) {
        deleteValue(new StatementDelete().deleteFrom(this.tableName).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).orderBy(orderingTerm));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr).where(expression).orderBy(orderingTerm).limit(i16));
    }

    public void updateValue(int i16, Column column, OrderingTerm orderingTerm, int i17) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, orderingTerm, i17);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).orderBy(orderingTerm));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm));
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i16) {
        return getOneRowFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getValueFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(1L).offset(i16));
    }

    public void updateValue(int i16, Column column, OrderingTerm orderingTerm, int i17, int i18) throws Throwable {
        updateRow(new Value[]{new Value(i16)}, new Column[]{column}, orderingTerm, i17, i18);
    }

    public void deleteValue(Expression expression, OrderingTerm orderingTerm, int i16, int i17) {
        deleteValue(new StatementDelete().deleteFrom(this.tableName).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i16) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr).where(expression).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(long j16, Column column) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column});
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i16, int i17) {
        return getAllRowsFromStatement(new StatementSelect().select(resultColumnConvertibleArr).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnBLOBFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnDoubleFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnFloatFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnIntFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnLongFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i16, int i17) {
        return getOneColumnStringFromStatement(new StatementSelect().select(resultColumnConvertible).from(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(long j16, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, expression);
    }

    public void deleteValue(OrderingTerm orderingTerm, int i16) {
        deleteValue(new StatementDelete().deleteFrom(this.tableName).orderBy(orderingTerm).limit(i16));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr).orderBy(orderingTerm).limit(i16));
    }

    public void updateValue(long j16, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(long j16, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void deleteValue(OrderingTerm orderingTerm, int i16, int i17) {
        deleteValue(new StatementDelete().deleteFrom(this.tableName).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(valueArr, new StatementUpdate().update(this.tableName).setColumnsToBindParameters(columnArr).orderBy(orderingTerm).limit(i16).offset(i17));
    }

    public void updateValue(long j16, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(long j16, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(j16)}, new Column[]{column}, orderingTerm, i16, i17);
    }

    private void deleteValue(StatementDelete statementDelete) {
        Handle handle = this.database.getHandle(true);
        try {
            handle.execute(statementDelete);
        } finally {
            handle.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void insertRows(Collection<Value[]> collection, StatementInsert statementInsert, Handle handle) {
        PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementInsert);
        for (Value[] valueArr : collection) {
            preparedStatementPreparedWithMainStatement.reset();
            preparedStatementPreparedWithMainStatement.bindRow(valueArr);
            preparedStatementPreparedWithMainStatement.step();
        }
        preparedStatementPreparedWithMainStatement.finalizeStatement();
    }

    private void updateRow(Value[] valueArr, StatementUpdate statementUpdate) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(true);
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
            handle.invalidate();
        } catch (Throwable th7) {
            th = th7;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public void updateValue(float f16, Column column) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column});
    }

    public void updateValue(float f16, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column}, expression);
    }

    public void updateValue(float f16, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(float f16, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void updateValue(float f16, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(float f16, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(f16)}, new Column[]{column}, orderingTerm, i16, i17);
    }

    public void updateValue(double d16, Column column) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column});
    }

    public void updateValue(double d16, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, expression);
    }

    public void updateValue(double d16, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(double d16, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void updateValue(double d16, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(double d16, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(d16)}, new Column[]{column}, orderingTerm, i16, i17);
    }

    public void updateValue(String str, Column column) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column});
    }

    public void updateValue(String str, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression);
    }

    public void updateValue(String str, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(String str, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void updateValue(String str, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(String str, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, orderingTerm, i16, i17);
    }

    public void updateValue(byte[] bArr, Column column) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column});
    }

    public void updateValue(byte[] bArr, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression);
    }

    public void updateValue(byte[] bArr, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(byte[] bArr, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void updateValue(byte[] bArr, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(byte[] bArr, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, orderingTerm, i16, i17);
    }

    public void updateValue(Value value, Column column) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column});
    }

    public void updateValue(Value value, Column column, Expression expression) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, expression);
    }

    public void updateValue(Value value, Column column, Expression expression, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, expression, orderingTerm, i16);
    }

    public void updateValue(Value value, Column column, Expression expression, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, expression, orderingTerm, i16, i17);
    }

    public void updateValue(Value value, Column column, OrderingTerm orderingTerm, int i16) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, orderingTerm, i16);
    }

    public void updateValue(Value value, Column column, OrderingTerm orderingTerm, int i16, int i17) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, orderingTerm, i16, i17);
    }
}
