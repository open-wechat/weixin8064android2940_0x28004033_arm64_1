package com.tencent.mm.sdk.platformtools;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class y2 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e16) {
            throw new RuntimeException("Initialize MD5 failed.", e16);
        }
    }
}
