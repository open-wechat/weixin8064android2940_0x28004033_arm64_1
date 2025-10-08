package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.ui.report.KV17560Reporter;

/* loaded from: classes3.dex */
public class j4 implements tw4.e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189045a;

    public j4(ImageGalleryUI imageGalleryUI) {
        this.f189045a = imageGalleryUI;
    }

    @Override // tw4.e8
    public void a() throws Exception {
        ImageGalleryUI imageGalleryUI = this.f189045a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var != null) {
            if (n0Var.f189155w.a(imageGalleryUI.A7()) != null) {
                return;
            }
        }
        if (imageGalleryUI.f188706y) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "%d handle single click event. isFinishing = %b  isDestoryed = %b  destroyCalled = %b", Integer.valueOf(imageGalleryUI.hashCode()), Boolean.valueOf(imageGalleryUI.isFinishing()), Boolean.valueOf(imageGalleryUI.isDestroyed()), Boolean.valueOf(imageGalleryUI.N1));
            if (imageGalleryUI.isFinishing() || imageGalleryUI.isDestroyed() || imageGalleryUI.N1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "call click on finishing or finished, just return", null);
                return;
            }
            if (imageGalleryUI.e8()) {
                imageGalleryUI.N3 = false;
                if (w9.I()) {
                    ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
                }
                if (imageGalleryUI.m8()) {
                    imageGalleryUI.Z7();
                    v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
                    n0 n0Var2 = imageGalleryUI.f188641h;
                    ((u40.s) vVar).Na(imageGalleryUI, n0Var2 != null ? n0Var2.w() : null, 1, 1);
                    return;
                }
                imageGalleryUI.e9(false);
                v40.v vVar2 = (v40.v) bv4.n0.c(v40.v.class);
                n0 n0Var3 = imageGalleryUI.f188641h;
                ((u40.s) vVar2).Na(imageGalleryUI, n0Var3 != null ? n0Var3.w() : null, 1, 2);
                return;
            }
            boolean zF8 = imageGalleryUI.f8();
            com.tencent.mm.ui.report.c0 c0Var = com.tencent.mm.ui.report.c0.PressToClose;
            if (!zF8 || !imageGalleryUI.f188687t2) {
                if (imageGalleryUI.F2 != 1) {
                    KV17560Reporter.c(imageGalleryUI).b(c0Var);
                    imageGalleryUI.onBackPressed();
                    return;
                }
                return;
            }
            imageGalleryUI.N3 = false;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_click_image_close_gallery_enable, 0) == 1) {
                if (imageGalleryUI.F2 != 1) {
                    KV17560Reporter.c(imageGalleryUI).b(c0Var);
                    imageGalleryUI.onBackPressed();
                    v40.v vVar3 = (v40.v) bv4.n0.c(v40.v.class);
                    n0 n0Var4 = imageGalleryUI.f188641h;
                    ((u40.s) vVar3).Na(imageGalleryUI, n0Var4 != null ? n0Var4.w() : null, 1, 3);
                    return;
                }
                return;
            }
            if (imageGalleryUI.m8()) {
                imageGalleryUI.Z7();
                v40.v vVar4 = (v40.v) bv4.n0.c(v40.v.class);
                n0 n0Var5 = imageGalleryUI.f188641h;
                ((u40.s) vVar4).Na(imageGalleryUI, n0Var5 != null ? n0Var5.w() : null, 1, 1);
                return;
            }
            imageGalleryUI.e9(false);
            v40.v vVar5 = (v40.v) bv4.n0.c(v40.v.class);
            n0 n0Var6 = imageGalleryUI.f188641h;
            ((u40.s) vVar5).Na(imageGalleryUI, n0Var6 != null ? n0Var6.w() : null, 1, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // tw4.e8
    public void b() throws Exception {
        ?? r16;
        ImageGalleryUI imageGalleryUI = this.f189045a;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var == null || n0Var.w() == null) {
            return;
        }
        KV17560Reporter.c(imageGalleryUI).b(com.tencent.mm.ui.report.c0.PullDownToClose);
        com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
        if (i8VarW != null && (i8VarW.isVideo() || i8VarW.L2())) {
            boolean z16 = imageGalleryUI.f188687t2;
            if (imageGalleryUI.f188683s2) {
                r16 = 3;
            } else {
                r16 = z16;
                if (i8VarW.getMsgId() != imageGalleryUI.H2) {
                    r16 = 2;
                }
            }
            int i16 = r16;
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            ImageGalleryUI imageGalleryUI2 = this.f189045a;
            ((u40.s) vVar).Pa(imageGalleryUI2, i8VarW, 1, 1, i16, imageGalleryUI2.V6(i8VarW));
        }
        imageGalleryUI.O8();
    }
}
