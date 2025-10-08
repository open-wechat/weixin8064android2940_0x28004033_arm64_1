package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.tav.core.AssetExtension;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.u26;

/* loaded from: classes3.dex */
public class r3 extends e implements com.tencent.mm.sdk.platformtools.d4, hb0.s0, nt0.g {

    /* renamed from: e */
    public HashMap f189296e;

    /* renamed from: f */
    public final nt0.i f189297f;

    /* renamed from: g */
    public boolean f189298g;

    public r3(n0 n0Var) {
        super(n0Var);
        this.f189298g = false;
        this.f189296e = new HashMap();
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().b(this, Looper.getMainLooper());
        this.f189297f = new nt0.i();
    }

    @Override // nt0.g
    public void M5() {
    }

    @Override // nt0.g
    public void P0() {
    }

    @Override // nt0.g
    public void W3() {
    }

    @Override // nt0.g
    public void c3() {
    }

    @Override // com.tencent.mm.ui.chatting.gallery.e
    public boolean h(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.h(gaVar, i8Var, i16);
        Bitmap bitmapA = com.tencent.mm.sdk.platformtools.j.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false), 1.0f);
        HashMap map = this.f189296e;
        if (map != null) {
            map.put(i8Var.I0(), new b8(i8Var, i16));
        }
        t(gaVar, false);
        gaVar.c();
        View view = (View) gaVar.f188956f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "filling", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Lcom/tencent/mm/storage/MsgInfo;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "filling", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Lcom/tencent/mm/storage/MsgInfo;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        gaVar.c();
        gaVar.f188957g.setImageBitmap(bitmapA);
        gaVar.c();
        gaVar.f188957g.setVisibility(0);
        gaVar.c();
        View view2 = gaVar.f188960j;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "filling", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Lcom/tencent/mm/storage/MsgInfo;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "filling", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Lcom/tencent/mm/storage/MsgInfo;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        gaVar.f188960j.setTag(t2VarG);
        u26 u26Var = t2VarG == null ? null : t2VarG.E;
        if (u26Var == null) {
            gaVar.f188961k.setVisibility(8);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411249d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGallerySightHandler", " there is no attachurl, show more info btn", null);
            String str = u26Var.f411251f;
            String str2 = u26Var.f411252g;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                gaVar.f188961k.setVisibility(8);
            } else {
                gaVar.f188961k.setText(str);
                gaVar.f188961k.setVisibility(0);
                gaVar.f188961k.setTag(i8Var);
            }
        } else {
            gaVar.f188961k.setVisibility(0);
            gaVar.f188961k.setText(this.f188867d.f189142g.getString(R.string.j8h, Integer.valueOf(u26Var.f411250e)));
            String string = this.f188867d.f189142g.getString(R.string.j8h);
            if (u26Var.f411250e / 60 > 0) {
                string = string + this.f188867d.f189142g.getString(R.string.j8j, Integer.valueOf(u26Var.f411250e / 60));
            }
            if (u26Var.f411250e % 60 > 0) {
                string = string + this.f188867d.f189142g.getString(R.string.j8k, Integer.valueOf(u26Var.f411250e % 60));
            }
            gaVar.f188961k.setText(string + this.f188867d.f189142g.getString(R.string.j8i));
            gaVar.f188961k.setTag(i8Var);
        }
        gaVar.c();
        if (!(gaVar.f188956f instanceof VideoSightView)) {
            return true;
        }
        TextView textView = gaVar.f188961k;
        gaVar.c();
        com.tencent.mm.pluginsdk.ui.tools.q7.a(textView, (VideoSightView) gaVar.f188956f);
        return true;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        HashMap map;
        b8 b8Var;
        com.tencent.mm.storage.i8 i8Var;
        aw0.t2 t2VarN;
        String str = p0Var.f260401a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (map = this.f189296e) == null || (b8Var = (b8) map.get(str)) == null || (i8Var = b8Var.f188816a) == null || i8Var.I0() == null || !i8Var.I0().equals(str) || (t2VarN = n(i8Var)) == null) {
            return;
        }
        if (i8Var.C2() || t2VarN.f9972i == 198) {
            if (o(b8Var)) {
                co.a.makeText(this.f188867d.f189142g, R.string.k78, 0).show();
                return;
            }
            return;
        }
        int iF = aw0.b3.f(t2VarN);
        int i16 = b8Var.f188817b;
        ga gaVarJ = j(i16);
        if (this.f188867d.f189142g.A7() == i16 && gaVarJ != null) {
            gaVarJ.c();
            gaVarJ.f188959i.setVisibility(0);
            gaVarJ.c();
            gaVarJ.f188959i.setProgress(iF);
        } else if (gaVarJ == null) {
            return;
        }
        gaVarJ.d();
        if (iF >= gaVarJ.f188959i.getMax() && o(b8Var)) {
            r(i8Var, gaVarJ);
        }
    }

    public final void m(aw0.t2 t2Var, ga gaVar) {
        if (t2Var == null) {
            return;
        }
        aw0.b3.C(t2Var.d());
        gaVar.c();
        gaVar.f188959i.setVisibility(0);
        gaVar.c();
        gaVar.f188959i.setProgress(aw0.b3.f(t2Var));
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().b(this, Looper.getMainLooper());
    }

    public aw0.t2 n(com.tencent.mm.storage.i8 i8Var) {
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        return aw0.b3.g(strI0);
    }

    public final boolean o(b8 b8Var) {
        if (b8Var == null) {
            return false;
        }
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().y(this);
        int iA7 = this.f188867d.f189142g.A7();
        int i16 = b8Var.f188817b;
        if (iA7 != i16) {
            this.f188867d.f189148p.k(i16);
            return false;
        }
        ga gaVarJ = j(i16);
        if (gaVarJ == null) {
            return true;
        }
        gaVarJ.c();
        gaVarJ.f188959i.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ga gaVarV;
        n0 n0Var = this.f188867d;
        if (n0Var == null || (gaVarV = n0Var.v()) == null || gaVarV.f188955e == null) {
            return false;
        }
        gaVarV.c();
        if (gaVarV.f188955e.getVisibility() != 0) {
            return false;
        }
        t(gaVarV, true);
        return false;
    }

    public final void r(com.tencent.mm.storage.i8 i8Var, ga gaVar) {
        if (this.f189298g) {
            return;
        }
        gaVar.c();
        View view = gaVar.f188960j;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), false);
        ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ma(strCb, i8Var.getMsgId(), 3);
        if (i8Var.C2()) {
            co.a.makeText(this.f188867d.f189142g, R.string.k78, 0).show();
            return;
        }
        if (strCb == null || !com.tencent.mm.vfs.w6.k(strCb)) {
            co.a.makeText(this.f188867d.f189142g, R.string.k78, 0).show();
            return;
        }
        this.f188867d.f189142g.getContext().getWindow().addFlags(128);
        Boolean bool = (Boolean) gaVar.f188954d.get(strCb);
        if (bool == null || !bool.booleanValue()) {
            gaVar.c();
            ((View) gaVar.f188956f).setTag(strCb);
            gaVar.c();
            gaVar.f188958h.setVisibility(8);
            gaVar.c();
            gaVar.f188956f.stop();
            if (this.f188867d.f189142g.D7(i8Var.getMsgId()) == 3) {
                gaVar.c();
                gaVar.f188956f.setMute(true);
            } else {
                gaVar.c();
                gaVar.f188956f.setMute(false);
            }
            gaVar.c();
            if (gaVar.f188956f instanceof VideoSightView) {
                gaVar.c();
                ((VideoSightView) gaVar.f188956f).setIsAdVideo(n0.F(i8Var));
            }
            gaVar.c();
            gaVar.f188956f.setVideoPath(strCb);
            gaVar.c();
            if (gaVar.f188956f.b(this.f188867d.f189142g.getContext(), false)) {
                gaVar.c();
                View view2 = (View) gaVar.f188956f;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                gaVar.c();
                gaVar.f188957g.setVisibility(8);
            } else {
                gaVar.c();
                gaVar.f188958h.setVisibility(0);
                gaVar.c();
                gaVar.f188958h.setOnClickListener(new q3(this, gaVar));
                gaVar.c();
                View view3 = (View) gaVar.f188956f;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                gaVar.c();
                gaVar.f188957g.setVisibility(0);
            }
            this.f189297f.c(this);
        }
        gaVar.c();
        View view4 = (View) gaVar.f188956f;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", AssetExtension.SCENE_PLAY, "(Lcom/tencent/mm/storage/MsgInfo;Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void s() {
        SparseArray sparseArray = this.f188867d.f367770f;
        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
            int iKeyAt = sparseArray.keyAt(i16);
            if (sparseArray.get(iKeyAt) != null && ((View) sparseArray.get(iKeyAt)).getTag() != null) {
                ga gaVar = (ga) ((View) sparseArray.get(iKeyAt)).getTag();
                if (gaVar.f188955e != null) {
                    gaVar.c();
                    if (gaVar.f188955e.getVisibility() == 0) {
                        gaVar.c();
                        gaVar.f188956f.setVideoCallback(null);
                        gaVar.c();
                        if (((View) gaVar.f188956f).getVisibility() == 0) {
                            t(gaVar, false);
                            gaVar.c();
                            if (gaVar.f188956f != null) {
                                gaVar.c();
                                gaVar.f188956f.stop();
                            }
                            this.f189297f.a();
                            this.f188867d.f189142g.getContext().getWindow().clearFlags(128);
                        }
                    }
                }
            }
        }
    }

    public void t(ga gaVar, boolean z16) {
        if (gaVar == null) {
            return;
        }
        gaVar.c();
        gaVar.f188959i.setVisibility(8);
        if (z16) {
            gaVar.c();
            gaVar.f188957g.setVisibility(8);
            gaVar.c();
            View view = (View) gaVar.f188956f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "switchState", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "switchState", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        gaVar.c();
        gaVar.f188957g.setVisibility(0);
        gaVar.c();
        View view2 = (View) gaVar.f188956f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "switchState", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGallerySightHandler", "switchState", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
