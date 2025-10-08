package ub4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import rg0.j1;
import wq4.vp;

/* loaded from: classes7.dex */
public final class r extends ki3.a implements tb4.b0, tb4.a0 {

    /* renamed from: f */
    public final EditorPanelHolder f371959f;

    /* renamed from: g */
    public final EditorPanelHolder f371960g;

    /* renamed from: h */
    public final Context f371961h;

    /* renamed from: i */
    public final View f371962i;

    /* renamed from: m */
    public final ImageView f371963m;

    /* renamed from: n */
    public final ImageView f371964n;

    /* renamed from: o */
    public final oh5.g f371965o;

    /* renamed from: p */
    public final oh5.g f371966p;

    /* renamed from: q */
    public final List f371967q;

    /* renamed from: r */
    public final List f371968r;

    /* renamed from: s */
    public final List f371969s;

    /* renamed from: t */
    public final List f371970t;

    /* renamed from: u */
    public final List f371971u;

    /* renamed from: v */
    public boolean f371972v;

    /* renamed from: w */
    public final Object f371973w;

    /* renamed from: x */
    public int f371974x;

    /* renamed from: y */
    public int f371975y;

    /* renamed from: z */
    public final di5.r f371976z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ViewGroup parent, EditorPanelHolder previewHolder, EditorPanelHolder editHolder, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(previewHolder, "previewHolder");
        kotlin.jvm.internal.o.g(editHolder, "editHolder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f371959f = previewHolder;
        this.f371960g = editHolder;
        Context context = parent.getContext();
        this.f371961h = context;
        this.f371962i = parent.findViewById(R.id.d7d);
        ImageView imageView = (ImageView) parent.findViewById(R.id.d7c);
        this.f371963m = imageView;
        ImageView imageView2 = (ImageView) parent.findViewById(R.id.d7e);
        this.f371964n = imageView2;
        this.f371965o = oh5.h.a(new g(this));
        this.f371966p = oh5.h.a(new f(this));
        this.f371967q = ph5.c0.i(new HashMap(), new HashMap());
        this.f371968r = ph5.c0.i(new ArrayList(), new ArrayList());
        this.f371969s = ph5.c0.i(new ArrayList(), new ArrayList());
        this.f371970t = ph5.c0.i(new HashSet(), new HashSet());
        this.f371971u = ph5.c0.i(new kj3.d(kj3.e.f290628m), new kj3.d(kj3.e.f290629n));
        this.f371973w = new Object();
        this.f371976z = new e(this);
        parent.setVisibility(0);
        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_caption, -1));
        imageView2.setImageDrawable(context.getResources().getDrawable(R.raw.popvideo_post_selected_origin));
        imageView.setOnClickListener(new d(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024e  */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v46, types: [fo.c] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [int] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v14, types: [fo.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void z(ub4.r r18, int r19) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ub4.r.z(ub4.r, int):void");
    }

    public final void A(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (!w6.k(path)) {
            m2.e("MicroMsg.EditorCaptionPlugin", "file not exist ".concat(path), null);
            return;
        }
        List list = this.f371967q;
        if (((HashMap) list.get(0)).get(path) == null) {
            ((Map) list.get(0)).put(path, new b());
        }
    }

    public final void B(int i16) {
        g1 g1VarD = D();
        int i17 = g1.f371904J;
        g1VarD.i(i16, null);
        this.f371964n.setVisibility(4);
    }

    public final z C() {
        return (z) ((oh5.n) this.f371966p).getValue();
    }

    public final g1 D() {
        return (g1) ((oh5.n) this.f371965o).getValue();
    }

    public final ArrayList E(int i16) {
        long j16;
        List list = this.f371969s;
        ((ArrayList) list.get(i16)).clear();
        long j17 = 0;
        for (mj3.a aVar : (Iterable) this.f371968r.get(i16)) {
            b bVar = (b) ((HashMap) this.f371967q.get(i16)).get(aVar.f305614a);
            float f16 = aVar.f305617d;
            long j18 = aVar.f305616c;
            long j19 = aVar.f305615b;
            if (bVar != null) {
                int size = bVar.f371877g.size();
                String str = aVar.f305614a;
                if (size != 0) {
                    m2.j("MicroMsg.EditorCaptionPlugin", "set translate caption. path:" + str, null);
                    for (vp vpVar : bVar.f371877g) {
                        if (vpVar.f412714f < j19 || vpVar.f412713e > j18) {
                            j16 = j18;
                        } else {
                            vp vpVar2 = new vp();
                            j16 = j18;
                            vpVar2.f412716h = vpVar.f412716h;
                            vpVar2.f412712d = vpVar.f412712d;
                            vpVar2.f412713e = ((int) ((vpVar.f412713e - j19) / f16)) + j17;
                            vpVar2.f412714f = ((int) ((vpVar.f412714f - j19) / f16)) + j17;
                            ((ArrayList) list.get(i16)).add(vpVar2);
                        }
                        j18 = j16;
                    }
                } else if (bVar.f371884q == 0 && bVar.f371883p) {
                    m2.j("MicroMsg.EditorCaptionPlugin", "set default caption. path:" + str, null);
                    vp vpVar3 = new vp();
                    vpVar3.f412716h = -1L;
                    String strR = is4.a.r(this.f371961h, R.string.k6l);
                    kotlin.jvm.internal.o.f(strR, "getString(...)");
                    byte[] bytes = strR.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    vpVar3.f412712d = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                    vpVar3.f412713e = ((int) (j19 / f16)) + j17;
                    vpVar3.f412714f = ((int) (j18 / f16)) + j17;
                    vpVar3.f412715g = true;
                    ((ArrayList) list.get(i16)).add(vpVar3);
                }
            }
            j17 += (int) ((j18 - j19) / f16);
        }
        m2.j("MicroMsg.EditorCaptionPlugin", "type:" + i16 + ", scriptTransResult size:" + ((ArrayList) list.get(i16)).size(), null);
        return (ArrayList) list.get(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x008a A[LOOP:1: B:130:0x005c->B:143:0x008a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0088 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String F() {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ub4.r.F():java.lang.String");
    }

    public final void G(int i16) {
        boolean z16;
        Object next;
        List list = this.f371971u;
        ArrayList arrayList = new ArrayList(((kj3.d) list.get(i16)).f290619g);
        List list2 = this.f371969s;
        Iterable iterable = (Iterable) list2.get(i16);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (true) {
            z16 = false;
            if (!it.hasNext()) {
                break;
            }
            vp vpVar = (vp) it.next();
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (((vp) next).f412716h == vpVar.f412716h) {
                        break;
                    }
                }
            }
            vp vpVar2 = (vp) next;
            if (vpVar2 != null) {
                vpVar.f412712d = vpVar2.f412712d;
            }
            arrayList2.add(vpVar);
        }
        Iterator it6 = ((Iterable) list2.get(i16)).iterator();
        while (it6.hasNext()) {
            if (!((vp) it6.next()).f412715g) {
                g1 g1VarD = D();
                g1VarD.getClass();
                List list3 = g1VarD.A;
                ((k0) list3.get(i16)).f371944f.clear();
                vp vpVar3 = new vp();
                vpVar3.f412713e = -2L;
                vpVar3.f412714f = -1L;
                ((k0) list3.get(i16)).f371944f.add(vpVar3);
                ((k0) list3.get(i16)).f371944f.add(vpVar3);
                ((k0) list3.get(i16)).f371944f.addAll(arrayList2);
                vp vpVar4 = new vp();
                vpVar4.f412713e = 2147483645L;
                vpVar4.f412714f = 2147483646L;
                ((k0) list3.get(i16)).f371944f.add(vpVar4);
                ((k0) list3.get(i16)).f371944f.add(vpVar4);
                ((k0) D().A.get(i16)).notifyDataSetChanged();
                z16 = true;
            }
        }
        ((kj3.d) list.get(i16)).f290619g.clear();
        ((kj3.d) list.get(i16)).f290619g.addAll(arrayList2);
        if (this.f371964n.getVisibility() == 0) {
            if (z16) {
                D().k(i16);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_1_INT", i16);
            bundle.putByteArray("PARAM_1_BYTEARRAY", ((kj3.d) list.get(i16)).toProtoBuf().toByteArray());
            this.f289929d.l(ui3.y.f373218h2, bundle);
        }
    }

    public final void H(byte[] transResult) {
        Object next;
        kotlin.jvm.internal.o.g(transResult, "transResult");
        try {
            vp vpVar = new vp();
            try {
                vpVar.parseFrom(transResult);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                vpVar = null;
            }
            if (vpVar != null) {
                int i16 = 0;
                for (Object obj : this.f371971u) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    Iterator it = ((kj3.d) obj).f290619g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((vp) next).f412716h == vpVar.f412716h) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    vp vpVar2 = (vp) next;
                    if (vpVar2 != null) {
                        I(i16, vpVar2);
                    }
                    i16 = i17;
                }
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.EditorCaptionPlugin", e17, "", new Object[0]);
        }
    }

    public final void I(int i16, vp transResult) {
        C().f371997d = i16;
        z zVarC = C();
        zVarC.getClass();
        kotlin.jvm.internal.o.g(transResult, "transResult");
        zVarC.f372004n = 0;
        long j16 = transResult.f412713e;
        Iterator it = zVarC.f371999f.f371991e.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((vp) next).f412713e == j16) {
                zVarC.f372003m = i17;
            }
            i17 = i18;
        }
        int i19 = zVarC.f372003m;
        m2.j("MicroMsg.EditorEditCaptionView", "scrollToTimeMs " + transResult.f412713e + ' ' + zVarC.f372003m, null);
        RecyclerView.LayoutManager layoutManager = zVarC.f371998e.getLayoutManager();
        if (layoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView", "selectCaption", "(Lcom/tencent/mm/protocal/protobuf/CCTransResult;)V", "Undefined", "scrollToPosition", "(I)V");
            layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(layoutManager, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorEditCaptionView", "selectCaption", "(Lcom/tencent/mm/protocal/protobuf/CCTransResult;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        ((rd5.t0) rd5.t0.f344539d).E(zVarC.f372005o, 0L);
        C().f371999f.f371991e.clear();
        z zVarC2 = C();
        List items = (List) this.f371969s.get(i16);
        zVarC2.getClass();
        kotlin.jvm.internal.o.g(items, "items");
        zVarC2.f371999f.f371991e.addAll(items);
        C().f371999f.notifyDataSetChanged();
        C().f372000g.e();
        EditorPanelHolder editorPanelHolder = this.f371960g;
        if (!(editorPanelHolder.f146767h != null)) {
            editorPanelHolder.setCoverByKeyboard(true);
            if (!(C().f372001h != null)) {
                C().setCancelClickListener(new n(this));
                C().setSureClickListener(new o(this));
            }
            EditorPanelHolder.k(editorPanelHolder, C(), null, 2, null);
            editorPanelHolder.setOnVisibleChangeCallback(new p(this));
        }
        editorPanelHolder.setShow(true);
    }

    public final void J(byte[] transResult, int i16, int i17, String str) {
        Object next;
        kotlin.jvm.internal.o.g(transResult, "transResult");
        try {
            vp vpVar = new vp();
            try {
                vpVar.parseFrom(transResult);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                vpVar = null;
            }
            if (vpVar != null) {
                int i18 = 0;
                for (Object obj : this.f371971u) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    kj3.d dVar = (kj3.d) obj;
                    Iterator it = dVar.f290619g.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((vp) next).f412716h == vpVar.f412716h) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    vp vpVar2 = (vp) next;
                    if (vpVar2 != null) {
                        D().m(i18, vpVar);
                        dVar.f290620h = i16;
                        dVar.f290621i = i17;
                        dVar.f290622j = str;
                        vpVar2.f412712d = vpVar.f412712d;
                        Bundle bundle = new Bundle();
                        bundle.putInt("PARAM_1_INT", i18);
                        bundle.putByteArray("PARAM_1_BYTEARRAY", dVar.toProtoBuf().toByteArray());
                        this.f289929d.l(ui3.y.f373218h2, bundle);
                    }
                    i18 = i19;
                }
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.EditorCaptionPlugin", e17, "", new Object[0]);
        }
    }

    @Override // tb4.a0
    public void c(long j16) {
        if (this.f371972v) {
            D().j(0, j16);
            D().j(1, j16);
        }
    }

    @Override // tb4.b0
    public void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16) {
        List list = this.f371968r;
        ((ArrayList) list.get(0)).clear();
        if (h1Var != null) {
            for (i1 i1Var : h1Var.m()) {
                String str = i1Var.f165545a;
                l65.j jVar = i1Var.f165556l;
                mj3.a aVar = new mj3.a(str, jVar.f296191f, jVar.f296192g, jVar.f296193h);
                ((ArrayList) list.get(0)).add(aVar);
                m2.j("MicroMsg.EditorCaptionPlugin", "update script:" + aVar, null);
            }
        }
        if (this.f371972v) {
            E(0);
            G(0);
        }
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // ki3.r2
    public void release() {
        C().f372000g.f197543b = null;
        Iterator it = this.f371967q.iterator();
        while (it.hasNext()) {
            Iterator it5 = ((HashMap) it.next()).entrySet().iterator();
            while (it5.hasNext()) {
                b bVar = (b) ((Map.Entry) it5.next()).getValue();
                bVar.getClass();
                j1.n().f345592b.s(3835, bVar);
                try {
                    bVar.f371888u = true;
                    fo.c cVar = bVar.f371876f;
                    if (cVar != null) {
                        cVar.g();
                    }
                    bVar.f371876f = null;
                } catch (Exception e16) {
                    m2.n("MicroMsg.EditCaptionDataManager", e16, "", new Object[0]);
                }
            }
        }
    }

    @Override // ki3.r2
    public void reset() {
        this.f371974x = 0;
        this.f371975y = 0;
        this.f371964n.setVisibility(4);
        this.f371972v = false;
        Iterator it = this.f371971u.iterator();
        while (it.hasNext()) {
            ((kj3.d) it.next()).f290619g.clear();
        }
        Iterator it5 = this.f371967q.iterator();
        while (it5.hasNext()) {
            ((HashMap) it5.next()).clear();
        }
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        ArrayList parcelableArrayList;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        Bundle bundle = configProvider.M;
        if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("media_list")) == null) {
            return;
        }
        int i16 = 0;
        for (Object obj : parcelableArrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) obj;
            if (galleryItem$MediaItem.getType() == 2) {
                String mOriginalPath = galleryItem$MediaItem.f130043d;
                kotlin.jvm.internal.o.f(mOriginalPath, "mOriginalPath");
                A(mOriginalPath);
            }
            i16 = i17;
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f371962i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorCaptionPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorCaptionPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
