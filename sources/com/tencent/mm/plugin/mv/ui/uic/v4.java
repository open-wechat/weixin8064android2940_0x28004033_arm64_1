package com.tencent.mm.plugin.mv.ui.uic;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.component.UIComponent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.h05;
import wq4.j05;
import wq4.zl5;

/* loaded from: classes10.dex */
public final class v4 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.j0 f142672d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.g0 f142673e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f142674f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.g0 f142675g;

    /* renamed from: h, reason: collision with root package name */
    public final MusicMvFlexLiveList f142676h;

    /* renamed from: i, reason: collision with root package name */
    public final pb3.t0 f142677i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f142678m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f142679n;

    /* renamed from: o, reason: collision with root package name */
    public ya3.f f142680o;

    /* renamed from: p, reason: collision with root package name */
    public final q4 f142681p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f142682q;

    /* renamed from: r, reason: collision with root package name */
    public kotlinx.coroutines.q2 f142683r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f142684s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        this.f142672d = j0Var;
        this.f142673e = j0Var;
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0();
        this.f142674f = j0Var2;
        this.f142675g = j0Var2;
        MusicMvFlexLiveList musicMvFlexLiveList = new MusicMvFlexLiveList(new m4(), new pb3.n0(), activity);
        this.f142676h = musicMvFlexLiveList;
        this.f142677i = new pb3.t0(musicMvFlexLiveList, new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvMakerFlexEditUIC$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new ya3.h(this.this$0.f142681p);
            }
        }, false);
        this.f142678m = oh5.h.a(new n4(this));
        this.f142679n = oh5.h.a(new p4(this));
        this.f142681p = new q4(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0305 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wq4.lh4 B3(com.tencent.mm.plugin.mv.ui.uic.v4 r26, wq4.lh4 r27, java.util.List r28, java.util.HashMap r29) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.v4.B3(com.tencent.mm.plugin.mv.ui.uic.v4, wq4.lh4, java.util.List, java.util.HashMap):wq4.lh4");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        com.tencent.mm.protobuf.g gVar;
        GalleryItem$MediaItem galleryItem$MediaItem;
        GalleryItem$MediaItem galleryItem$MediaItem2;
        GalleryItem$MediaItem galleryItem$MediaItem3;
        String str;
        FinderObject finderObject;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        ya3.b bVar;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        String str2;
        byte[] byteArrayExtra;
        if (i16 == 1025) {
            ca3.t.g().a().resume();
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new r4(this, intent, i17, null), 2, null);
            return;
        }
        if (i16 != 10041) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFlexEditUIC", "album preview callback", null);
        boolean z16 = false;
        int intExtra = intent != 0 ? intent.getIntExtra("PreviewItemObjCallbackAction", 0) : 0;
        j05 j05Var = new j05();
        if (intent != 0 && (byteArrayExtra = intent.getByteArrayExtra("PreviewItemObjCallback")) != null) {
            j05Var.parseFrom(byteArrayExtra);
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        arrayList.add(new ya3.c("", 0, 2 * jCurrentTimeMillis, -1));
        LinkedList selectItemList = j05Var.f402011e;
        kotlin.jvm.internal.o.f(selectItemList, "selectItemList");
        Iterator it = selectItemList.iterator();
        int i18 = 0;
        while (true) {
            if (!it.hasNext()) {
                this.f142684s = true;
                MusicMvFlexLiveList musicMvFlexLiveList = this.f142676h;
                MvvmList.v(musicMvFlexLiveList, arrayList, false, 2, null);
                musicMvFlexLiveList.C();
                if (arrayList.size() <= 0 || intExtra != 1) {
                    return;
                }
                this.f142672d.postValue(1);
                return;
            }
            Object next = it.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            zl5 zl5Var = (zl5) next;
            h05 h05Var = zl5Var.f416171d;
            if ((h05Var == null || h05Var.f400445e != 3) ? z16 : true) {
                String str3 = (h05Var == null || (str2 = h05Var.f400444d) == null) ? "" : str2;
                long j16 = jCurrentTimeMillis + i18;
                String str4 = zl5Var.f416172e;
                ya3.c cVar = new ya3.c(str3, 2, j16, str4 != null ? Integer.parseInt(str4) : 0);
                h05 h05Var2 = zl5Var.f416171d;
                if (h05Var2 != null && (finderObject = h05Var2.f400446f) != null) {
                    ya3.b bVar2 = new ya3.b(null, null, 3, null);
                    cVar.f433460i = bVar2;
                    bVar2.f433454b = finderObject;
                    FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                    cVar.f433461m = (objectDesc == null || (media2 = objectDesc.getMedia()) == null || (finderMedia2 = (FinderMedia) ph5.n0.Y(media2, 0)) == null) ? 0 : finderMedia2.getVideoDuration() * 1000;
                    FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                    if (objectDesc2 != null && (media = objectDesc2.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null && (bVar = cVar.f433460i) != null) {
                        bVar.f433453a = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
                    }
                }
                arrayList.add(cVar);
            } else {
                String str5 = (h05Var == null || (str = h05Var.f400444d) == null) ? "" : str;
                long j17 = jCurrentTimeMillis + i18;
                String str6 = zl5Var.f416172e;
                ya3.c cVar2 = new ya3.c(str5, 1, j17, str6 != null ? Integer.parseInt(str6) : 0);
                h05 h05Var3 = zl5Var.f416171d;
                if (h05Var3 != null && (gVar = h05Var3.f400447g) != null) {
                    byte[] bArrG = gVar.g();
                    ya3.a aVar = new ya3.a(0L, 0L, null, null, 0, 0, 63, null);
                    cVar2.f433459h = aVar;
                    h05 h05Var4 = zl5Var.f416171d;
                    if (h05Var4 != null && h05Var4.f400445e == 1) {
                        Parcelable.Creator<GalleryItem$MediaItem> CREATOR = GalleryItem$ImageMediaItem.CREATOR;
                        kotlin.jvm.internal.o.f(CREATOR, "CREATOR");
                        aVar.f433450d = (GalleryItem$MediaItem) ah0.v.X(bArrG, CREATOR);
                        ya3.a aVar2 = cVar2.f433459h;
                        Point pointM0 = com.tencent.mm.sdk.platformtools.x.m0(aVar2 != null ? aVar2.f433449c : null);
                        ya3.a aVar3 = cVar2.f433459h;
                        if (aVar3 != null) {
                            aVar3.f433451e = pointM0 != null ? pointM0.x : 0;
                        }
                        if (aVar3 != null) {
                            aVar3.f433452f = pointM0 != null ? pointM0.y : 0;
                        }
                    } else {
                        if (h05Var4 != null && h05Var4.f400445e == 2) {
                            Parcelable.Creator<GalleryItem$MediaItem> CREATOR2 = GalleryItem$VideoMediaItem.CREATOR;
                            kotlin.jvm.internal.o.f(CREATOR2, "CREATOR");
                            aVar.f433450d = (GalleryItem$MediaItem) ah0.v.X(bArrG, CREATOR2);
                        }
                    }
                    ya3.a aVar4 = cVar2.f433459h;
                    long j18 = 0;
                    if (aVar4 != null) {
                        aVar4.f433447a = (aVar4 == null || (galleryItem$MediaItem3 = aVar4.f433450d) == null) ? 0L : galleryItem$MediaItem3.f130047h;
                    }
                    if (aVar4 != null) {
                        aVar4.f433449c = (aVar4 == null || (galleryItem$MediaItem2 = aVar4.f433450d) == null) ? null : galleryItem$MediaItem2.n();
                    }
                    ya3.a aVar5 = cVar2.f433459h;
                    if (aVar5 != null) {
                        if (aVar5 != null && (galleryItem$MediaItem = aVar5.f433450d) != null) {
                            j18 = galleryItem$MediaItem.f130048i;
                        }
                        aVar5.f433448b = j18;
                    }
                    if (intent instanceof GalleryItem$VideoMediaItem) {
                        cVar2.f433461m = ((GalleryItem$VideoMediaItem) intent).f130059w;
                    }
                }
                arrayList.add(cVar2);
            }
            i18 = i19;
            z16 = false;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        c3 c3Var = (c3) c1VarA;
        Integer num = (Integer) c3Var.B3().getValue();
        if (num == null || num.intValue() != 1) {
            return false;
        }
        this.f142676h.d(new u4(c3Var, this));
        return true;
    }
}
