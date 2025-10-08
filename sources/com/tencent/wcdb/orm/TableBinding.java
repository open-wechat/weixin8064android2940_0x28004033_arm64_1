package com.tencent.wcdb.orm;

import com.tencent.wcdb.core.PreparedStatement;

/* loaded from: classes10.dex */
public interface TableBinding<T> {
    Field<T>[] allBindingFields();

    Binding baseBinding();

    void bindField(T t16, Field<T> field, int i16, PreparedStatement preparedStatement);

    Class<T> bindingType();

    <R extends T> R extractObject(Field<T>[] fieldArr, PreparedStatement preparedStatement, Class<R> cls);

    boolean isAutoIncrement(T t16);

    void setLastInsertRowId(T t16, long j16);
}
