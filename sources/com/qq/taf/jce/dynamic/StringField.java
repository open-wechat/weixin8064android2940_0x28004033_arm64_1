package com.qq.taf.jce.dynamic;

/* loaded from: classes11.dex */
public class StringField extends JceField {
    private String data;

    public StringField(String str, int i16) {
        super(i16);
        this.data = str;
    }

    public String get() {
        return this.data;
    }

    public void set(String str) {
        this.data = str;
    }
}
