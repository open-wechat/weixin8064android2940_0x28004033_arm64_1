package com.google.protobuf;

/* loaded from: classes14.dex */
public class mb extends IllegalArgumentException {
    public mb(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder(54);
        sb6.append("Unpaired surrogate at index ");
        sb6.append(i16);
        sb6.append(" of ");
        sb6.append(i17);
        super(sb6.toString());
    }
}
