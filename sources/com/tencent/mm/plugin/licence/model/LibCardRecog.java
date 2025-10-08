package com.tencent.mm.plugin.licence.model;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class LibCardRecog {
    private byte _hellAccFlag_;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("IDCardRecog");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/licence/model/LibCardRecog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/plugin/licence/model/LibCardRecog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native int recognizeBankCardGetVersion();

    public static native int recognizeBankCardInit(int i16, int i17, boolean z16);

    public static native int recognizeBankCardProcess(byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, BankCardInfo bankCardInfo, boolean[] zArr);

    public static native int recognizeBankCardRelease();

    public static native String recognizeBankCardSegmentNumber(String str, int i16, int[] iArr);

    public static native int recognizeCardInit(int i16, int i17, int i18);

    public static native int recognizeCardProcess(byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, CardInfo cardInfo, boolean[] zArr);

    public static native int recognizeCardRelease();
}
