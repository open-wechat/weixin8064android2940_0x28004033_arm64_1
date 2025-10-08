package com.tencent.mm.ui.tools;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class b8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g8 f197047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197048e;

    public b8(ShareImgUI shareImgUI, g8 g8Var, ArrayList arrayList) {
        this.f197047d = g8Var;
        this.f197048e = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShareImgUI shareImgUI = ((v7) this.f197047d).f197463a;
        ArrayList arrayList = this.f197048e;
        shareImgUI.f196917p = arrayList;
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareImgUI", "launch : fail, filePathList is null", null);
            shareImgUI.S6(1);
            shareImgUI.finish();
            return;
        }
        Iterator it = shareImgUI.f196917p.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (com.tencent.mm.sdk.platformtools.y1.c(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "%s is not image", str);
                shareImgUI.S6(1);
                shareImgUI.finish();
                return;
            }
        }
        String strResolveType = shareImgUI.getIntent().resolveType(shareImgUI);
        if (strResolveType == null || !strResolveType.contains("image")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "mime type is not image, try to set it", null);
            shareImgUI.getIntent().setDataAndType(shareImgUI.getIntent().getData(), "image/*");
        }
        ShareImgUI.O6(shareImgUI, false);
    }
}
