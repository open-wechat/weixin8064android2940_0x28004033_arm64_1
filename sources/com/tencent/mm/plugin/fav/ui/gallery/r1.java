package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Context;
import android.os.Looper;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.List;
import vz1.d2;
import vz1.g4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class r1 implements g1, m0 {

    /* renamed from: a */
    public h1 f95440a;

    /* renamed from: b */
    public final ArrayList f95441b;

    /* renamed from: c */
    public final Context f95442c;

    /* renamed from: d */
    public f1 f95443d;

    /* renamed from: e */
    public GridLayoutManager f95444e;

    /* renamed from: f */
    public t0 f95445f;

    /* renamed from: g */
    public boolean f95446g = false;

    /* renamed from: h */
    public int f95447h;

    /* renamed from: i */
    public List f95448i;

    /* renamed from: j */
    public int f95449j;

    public r1(Context context) {
        this.f95441b = null;
        new q3(Looper.getMainLooper());
        this.f95447h = 0;
        this.f95448i = new ArrayList();
        this.f95449j = 0;
        this.f95442c = context;
        this.f95441b = new ArrayList();
    }

    public static List a(r1 r1Var, List list) {
        r1Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int i16 = 0;
            while (true) {
                int size = i16 + 20;
                if (size >= list.size()) {
                    size = list.size();
                }
                list.size();
                ArrayList arrayListZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().Z7(list.subList(i16, size), null, null, null, false);
                if (arrayListZ7 != null && arrayListZ7.size() > 0) {
                    arrayList.addAll(arrayListZ7);
                }
                if (size >= list.size()) {
                    break;
                }
                i16 = size;
            }
        }
        return arrayList;
    }

    public static List b(r1 r1Var, d2 d2Var) {
        r1Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (d2Var != null && d2Var.field_favProto.f410838f.size() != 0) {
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[getFavMediaItemFromFavItemInfo] id = " + d2Var.field_id + ", dataList size = " + d2Var.field_favProto.f410838f.size(), null);
            int size = d2Var.field_favProto.f410838f.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                zk0 zk0Var = (zk0) d2Var.field_favProto.f410838f.get(size);
                int i16 = zk0Var.I;
                if (i16 == 2 || i16 == 4 || i16 == 15) {
                    arrayList.add(new w0(new j0(d2Var, zk0Var)));
                }
            }
        }
        return arrayList;
    }

    public RecyclerView.LayoutManager c(Context context) {
        if (this.f95444e == null) {
            i1 i1Var = new i1(this, context, 4);
            this.f95444e = i1Var;
            i1Var.B = new j1(this);
        }
        return this.f95444e;
    }

    public void d(boolean z16, int i16) {
        this.f95443d.f95360h = true;
        i0 i0Var = (i0) this.f95440a;
        if (z16) {
            i0Var.f(true, null);
        } else {
            ((GridLayoutManager) i0Var.f95375b.getLayoutManager()).y();
        }
        rg0.j1.i();
        rg0.j1.e().j(new q1(this, z16, i16));
    }
}
