package iq4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.pluginsdk.ui.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d05.z;
import ft2.p0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import mu0.r;
import qt1.s;
import st2.a0;
import tw4.e1;
import tw4.u7;
import wk5.i0;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f272046d;

    public p(q qVar) {
        this.f272046d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        FileSelectorUI fileSelectorUI;
        GalleryItem$MediaItem galleryItem$MediaItem;
        String str;
        ArrayList arrayList;
        int i16;
        String str2;
        q qVar;
        String str3;
        Class cls;
        ArrayList arrayList2;
        String str4;
        boolean z16;
        String str5;
        boolean z17;
        boolean z18;
        boolean z19;
        int i17;
        q qVar2;
        GalleryItem$MediaItem galleryItem$MediaItemX;
        boolean z26;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(v16);
        Object[] array = arrayList3.toArray();
        arrayList3.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag(R.id.hj1);
        kotlin.jvm.internal.o.f(tag, "getTag(...)");
        if (!(tag instanceof Integer)) {
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Number) tag).intValue();
        q qVar3 = this.f272046d;
        GalleryItem$MediaItem galleryItem$MediaItemX2 = qVar3.x(iIntValue);
        if (galleryItem$MediaItemX2 == null || x8.K0(galleryItem$MediaItemX2.f130043d)) {
            m2.e("MicroMsg.AlbumAdapter", "[onClick] null == item!", null);
            qVar3.notifyItemChanged(iIntValue);
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.AlbumAdapter", "click image path:" + galleryItem$MediaItemX2.f130043d, null);
        ArrayList arrayList4 = qVar3.f272051h;
        boolean zContains = arrayList4.contains(galleryItem$MediaItemX2);
        FileSelectorUI activity = qVar3.f272047d;
        if (zContains) {
            arrayList4.indexOf(galleryItem$MediaItemX2);
            qVar3.C(galleryItem$MediaItemX2);
            kotlin.jvm.internal.o.g(activity, "activity");
            ((jq4.m) z.f207384a.a(activity).a(jq4.m.class)).f282337i.remove(new v0(null, galleryItem$MediaItemX2, null, 5, null));
            d dVar = qVar3.f272057q;
            if (dVar != null) {
                dVar.a(iIntValue, false);
            }
            z18 = false;
            cls = jq4.m.class;
            fileSelectorUI = activity;
            z16 = true;
            z19 = true;
            str5 = "(Landroid/view/View;)V";
            i16 = iIntValue;
            qVar = qVar3;
            str3 = "onClick";
            str4 = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
            arrayList2 = arrayList4;
        } else {
            if (p0.j().f233543f == 3 && i0.n(galleryItem$MediaItemX2.f130051o, "image/gif", true) && !((gz.g) ((s) n0.c(s.class))).fa().n(galleryItem$MediaItemX2.f130043d)) {
                a0.o(13459, w6.l(galleryItem$MediaItemX2.f130043d) + ",1,,0");
                e1.S(activity, activity.getString(R.string.fjh));
                qVar3.notifyItemChanged(iIntValue);
                ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            fileSelectorUI = activity;
            if (!x8.K0(null) && kotlin.jvm.internal.o.b(null, "album_business_byp") && i0.n(galleryItem$MediaItemX2.f130051o, "image/gif", true) && !((gz.g) ((s) n0.c(s.class))).fa().s(galleryItem$MediaItemX2.f130043d)) {
                e1.S(fileSelectorUI, fileSelectorUI.getString(R.string.fin));
                qVar3.notifyItemChanged(iIntValue);
                ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            long jL = w6.l(galleryItem$MediaItemX2.f130043d);
            long j16 = ho.c.j();
            if (jL > j16) {
                u7.makeText(fileSelectorUI, fileSelectorUI.getString(R.string.cf8, x8.e0(j16)), 0).show();
                qVar3.notifyItemChanged(iIntValue);
                ((kp4.e) ((e00.j) n0.c(e00.j.class))).da(w6.o(galleryItem$MediaItemX2.f130043d), jL, 1, galleryItem$MediaItemX2.o() ? 2 : 1, fileSelectorUI.getIntent().getStringExtra("TO_USER"), galleryItem$MediaItemX2 instanceof GalleryItem$VideoMediaItem ? ((GalleryItem$VideoMediaItem) galleryItem$MediaItemX2).f130059w / 1000 : 0);
                ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (galleryItem$MediaItemX2 instanceof GalleryItem$VideoMediaItem) {
                if (p0.j().f233543f == 25) {
                    e0 e0Var = (e0) n0.c(e0.class);
                    d0 d0Var = d0.clicfg_ultron_album_video_max_select_duration_android;
                    int iSa = ((oy1.e) e0Var).sa(d0Var, 300);
                    oh5.g gVar = qVar3.f272056p;
                    Number number = (Number) ((oh5.n) gVar).getValue();
                    str = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                    int iIntValue2 = number.intValue();
                    if (iSa < iIntValue2) {
                        iSa = iIntValue2;
                    }
                    arrayList = arrayList4;
                    long j17 = iSa;
                    int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0Var, 300);
                    int iIntValue3 = ((Number) ((oh5.n) gVar).getValue()).intValue() - 1;
                    if (iSa2 < iIntValue3) {
                        iSa2 = iIntValue3;
                    }
                    long j18 = iSa2;
                    i17 = iIntValue;
                    qVar2 = qVar3;
                    if (((GalleryItem$VideoMediaItem) galleryItem$MediaItemX2).f130059w < r.Ka().Ma().f66758i * 1000) {
                        e1.F(fileSelectorUI, fileSelectorUI.getResources().getString(R.string.fk5, Integer.valueOf(r.Ka().Ma().f66758i)), "", false, new n(v16));
                        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    galleryItem$MediaItem = galleryItem$MediaItemX2;
                    if (r8.f130059w > j17 * 1000) {
                        e1.F(fileSelectorUI, fileSelectorUI.getResources().getString(R.string.fk6, Long.valueOf(j18)), "", false, new o(v16));
                        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    } else {
                        str2 = "(Landroid/view/View;)V";
                        str3 = "onClick";
                    }
                } else {
                    i17 = iIntValue;
                    qVar2 = qVar3;
                    str2 = "(Landroid/view/View;)V";
                    str3 = "onClick";
                    galleryItem$MediaItem = galleryItem$MediaItemX2;
                    str = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                    arrayList = arrayList4;
                }
                if (x8.K0(null) || !kotlin.jvm.internal.o.b(null, "album_business_bubble_media_by_coordinate")) {
                    qVar = qVar2;
                } else {
                    int i18 = ((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w;
                    qVar = qVar2;
                    int i19 = qVar.f272052i;
                    if (i18 >= (i19 * 1000) + 500) {
                        e1.S(fileSelectorUI, fileSelectorUI.getResources().getString(R.string.fk6, Integer.valueOf(i19)));
                        qVar.notifyItemChanged(i17);
                        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", str3, str2);
                        return;
                    }
                }
                i16 = i17;
            } else {
                galleryItem$MediaItem = galleryItem$MediaItemX2;
                str = EnvConsts.ACTIVITY_MANAGER_SRVNAME;
                arrayList = arrayList4;
                i16 = iIntValue;
                str2 = "(Landroid/view/View;)V";
                qVar = qVar3;
                str3 = "onClick";
            }
            if (fileSelectorUI.Q6() + arrayList.size() < qVar.f272049f) {
                arrayList2 = arrayList;
                arrayList2.add(galleryItem$MediaItem);
                str4 = str;
                kotlin.jvm.internal.o.g(fileSelectorUI, str4);
                cls = jq4.m.class;
                str5 = str2;
                ((jq4.m) z.f207384a.a(fileSelectorUI).a(jq4.m.class)).f282337i.add(new v0(null, galleryItem$MediaItem, null, 5, null));
                d dVar2 = qVar.f272057q;
                z16 = true;
                if (dVar2 != null) {
                    dVar2.a(i16, true);
                }
                arrayList2.size();
                z17 = false;
                z18 = false;
            } else {
                cls = jq4.m.class;
                arrayList2 = arrayList;
                str4 = str;
                z16 = true;
                str5 = str2;
                z17 = true;
                z18 = true;
            }
            qVar.notifyItemChanged(i16);
            z19 = z17;
        }
        if (z18) {
            int i26 = c4.f198366n;
            b4 b4Var = new b4(fileSelectorUI);
            b4Var.f198353c = fileSelectorUI.getString(R.string.cf9, Integer.valueOf(qVar.f272049f));
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
        } else {
            c cVar = qVar.f272048e;
            if (cVar != null) {
                int size = arrayList2.size();
                jq4.h hVar = ((jq4.g) cVar).f282308a;
                q qVar4 = hVar.f282318p;
                if (qVar4 != null && (galleryItem$MediaItemX = qVar4.x(i16)) != null) {
                    int i27 = hVar.f282316n;
                    if (z19) {
                        at2.m.f9124a.c(galleryItem$MediaItemX.f130043d, i27, i16);
                        hVar.d(size);
                        hVar.b(i16, false);
                    } else if (galleryItem$MediaItemX.getType() != z16 && galleryItem$MediaItemX.getType() == 2) {
                        z7 z7VarA = z7.a(galleryItem$MediaItemX.f130043d);
                        String str6 = z7VarA.f199965f;
                        if (str6 != null) {
                            String strK = e8.k(str6, false, false);
                            if (!str6.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        z2 z2VarO = a3.f199467a.o(z7VarA, null);
                        boolean zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
                        FileSelectorUI fileSelectorUI2 = hVar.f282309d;
                        if (zB) {
                            z26 = true;
                        } else {
                            e1.V(fileSelectorUI2.getContext(), fileSelectorUI2.getString(R.string.fjr));
                            z26 = false;
                        }
                        if (z26) {
                            at2.m.f9124a.c(galleryItem$MediaItemX.f130043d, i27, i16);
                            hVar.d(size);
                            hVar.b(i16, true);
                        } else {
                            q qVar5 = hVar.f282318p;
                            if (qVar5 != null) {
                                qVar5.C(galleryItem$MediaItemX);
                            }
                            kotlin.jvm.internal.o.g(fileSelectorUI2, str4);
                            ((jq4.m) z.f207384a.a(fileSelectorUI2).a(cls)).f282337i.remove(new v0(null, galleryItem$MediaItemX, null, 5, null));
                        }
                    } else {
                        at2.m.f9124a.c(galleryItem$MediaItemX.f130043d, i27, i16);
                        hVar.d(size);
                        hVar.b(i16, z16);
                    }
                    q qVar6 = hVar.f282318p;
                    if (!x8.L0(qVar6 != null ? qVar6.A() : null)) {
                        q qVar7 = hVar.f282318p;
                        ArrayList arrayListA = qVar7 != null ? qVar7.A() : null;
                        kotlin.jvm.internal.o.d(arrayListA);
                        Iterator it = arrayListA.iterator();
                        while (it.hasNext() && y1.c((String) it.next())) {
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$selectListener$1", "android/view/View$OnClickListener", str3, str5);
    }
}
