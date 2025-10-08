package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes7.dex */
public class p0 implements g4 {
    public p0(q0 q0Var) {
    }

    public void a(String str, dm.g gVar, String str2, boolean z16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "the download image data is success! filePath:" + str2, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "download image fail!  filePath:" + str2, null);
        }
    }
}
