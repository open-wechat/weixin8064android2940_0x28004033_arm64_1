package com.eclipsesource.mmv8.utils;

/* loaded from: classes8.dex */
public abstract class SingleTypeAdapter implements TypeAdapter {
    private int typeToAdapt;

    public SingleTypeAdapter(int i16) {
        this.typeToAdapt = i16;
    }

    @Override // com.eclipsesource.mmv8.utils.TypeAdapter
    public Object adapt(int i16, Object obj) {
        return i16 == this.typeToAdapt ? adapt(obj) : TypeAdapter.DEFAULT;
    }

    public abstract Object adapt(Object obj);
}
