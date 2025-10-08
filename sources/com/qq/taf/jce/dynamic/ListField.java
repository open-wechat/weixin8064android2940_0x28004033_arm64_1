package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public final class ListField extends JceField {
    private JceField[] data;

    public ListField(JceField[] jceFieldArr, int i16) {
        super(i16);
        this.data = jceFieldArr;
    }

    public JceField[] get() {
        return this.data;
    }

    public void set(int i16, JceField jceField) {
        this.data[i16] = jceField;
    }

    public int size() {
        return this.data.length;
    }

    public JceField get(int i16) {
        return this.data[i16];
    }

    public void set(JceField[] jceFieldArr) {
        this.data = jceFieldArr;
    }
}
