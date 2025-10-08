package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public final class MapField extends JceField {
    private JceField[] keys;
    private JceField[] values;

    public MapField(JceField[] jceFieldArr, JceField[] jceFieldArr2, int i16) {
        super(i16);
        this.keys = jceFieldArr;
        this.values = jceFieldArr2;
    }

    public JceField getKey(int i16) {
        return this.keys[i16];
    }

    public JceField[] getKeys() {
        return this.keys;
    }

    public JceField getValue(int i16) {
        return this.values[i16];
    }

    public JceField[] getValues() {
        return this.values;
    }

    public void setKey(int i16, JceField jceField) {
        this.keys[i16] = jceField;
    }

    public void setValue(int i16, JceField jceField) {
        this.values[i16] = jceField;
    }

    public int size() {
        return this.keys.length;
    }
}
