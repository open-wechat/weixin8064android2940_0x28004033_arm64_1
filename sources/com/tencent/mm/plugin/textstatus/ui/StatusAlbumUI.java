package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/StatusAlbumUI;", "Lcom/tencent/mm/ui/MMFragment;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StatusAlbumUI extends MMFragment implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public RefreshLoadMoreLayout f163525d;

    /* renamed from: e */
    public WxRecyclerView f163526e;

    /* renamed from: g */
    public p64.d f163528g;

    /* renamed from: h */
    public boolean f163529h;

    /* renamed from: i */
    public boolean f163530i;

    /* renamed from: m */
    public com.tencent.mm.ui.widget.dialog.r3 f163531m;

    /* renamed from: f */
    public final ArrayList f163527f = new ArrayList();

    /* renamed from: n */
    public final View.OnLongClickListener f163532n = new q2(this);

    public final void O() throws ParseException {
        u54.a aVar;
        b64.f fVar;
        Iterator it = this.f163527f.iterator();
        int i16 = 0;
        int i17 = 0;
        while (it.hasNext()) {
            c75.c cVar = (c75.c) it.next();
            if ((cVar instanceof u54.a) && (fVar = (aVar = (u54.a) cVar).f370157e) != null) {
                long j16 = fVar.field_CreateTime * 1000;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);
                Date date = simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(j16)));
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                int i18 = calendar.get(1);
                int i19 = calendar.get(5);
                if (i18 != i16) {
                    aVar.f370158f = DateFormat.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.jxl), j16).toString();
                    i16 = i18;
                } else {
                    aVar.f370158f = "";
                }
                if (i19 != i17) {
                    aVar.f370159g = DateFormat.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.jwc), j16).toString();
                    i17 = i19;
                } else {
                    aVar.f370159g = "";
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void dealContentView(View v16) {
        e64.p0 p0Var;
        kotlin.jvm.internal.o.g(v16, "v");
        super.dealContentView(v16);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(activity, new qo3.e(e64.p0.class, 9, true));
            e64.p0 p0Var2 = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity, 9, e64.p0.class);
            if (p0Var2 != null) {
                try {
                    p0Var = (e64.p0) ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).aa(9, "TextStatusCardExposed");
                } catch (Throwable unused) {
                    p0Var = null;
                }
                p0Var2.f219286d = p0Var != null ? p0Var.f219286d : null;
            }
        }
        View viewFindViewById = v16.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.f163526e = wxRecyclerView;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.StatusAlbumUI$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type == 0 ? new com.tencent.mm.plugin.textstatus.convert.album.a(this.this$0.f163532n) : new com.tencent.mm.plugin.textstatus.convert.album.a(this.this$0.f163532n);
            }
        }, this.f163527f, true);
        wxRecyclerAdapter.E = new j2(wxRecyclerAdapter, this);
        WxRecyclerView wxRecyclerView2 = this.f163526e;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        WxRecyclerView wxRecyclerView3 = this.f163526e;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("rvSelfHistory");
            throw null;
        }
        wxRecyclerView3.N(new k2(this));
        View viewFindViewById2 = v16.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById2;
        this.f163525d = refreshLoadMoreLayout;
        refreshLoadMoreLayout.setActionCallback(new n2(this, wxRecyclerAdapter));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f163525d;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("mRefreshLayout");
            throw null;
        }
        this.f163528g = new p64.d(wxRecyclerAdapter, refreshLoadMoreLayout2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusAlbumUI", "init OK", null);
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.d09;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.hg);
        setBackBtn(new i2(this));
        rg0.j1.d().a(5967, this);
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        p64.d dVar = this.f163528g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        rg0.j1.d().s(4245, dVar.f325320i);
        rg0.j1.d().s(5967, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ParseException {
        boolean z16;
        if (n1Var instanceof t54.a) {
            if (i16 == 0 && i17 == 0) {
                z16 = true;
            } else {
                Activity context = getContext();
                if (context != null) {
                    tw4.e1.r(context, context.getString(R.string.jv3), "");
                }
                z16 = false;
            }
            if (z16) {
                ArrayList arrayList = this.f163527f;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    c75.c cVar = (c75.c) it.next();
                    if (cVar instanceof u54.a) {
                        b64.f fVar = ((u54.a) cVar).f370157e;
                        if (kotlin.jvm.internal.o.b(fVar != null ? fVar.field_StatusID : null, ((t54.a) n1Var).f361596d)) {
                            arrayList.remove(cVar);
                            break;
                        }
                    }
                }
                O();
                WxRecyclerView wxRecyclerView = this.f163526e;
                if (wxRecyclerView == null) {
                    kotlin.jvm.internal.o.o("rvSelfHistory");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f163531m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public void onVisibilityChanged(boolean z16) {
        super.onVisibilityChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusAlbumUI", "[onVisibilityChanged]" + z16 + ' ' + this.f163530i, null);
        if (!z16 || this.f163530i) {
            return;
        }
        p64.d dVar = this.f163528g;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
        rg0.j1.d().g(new t54.f(dVar.f325317f, null, null, null, null, 30, null));
        this.f163530i = true;
    }

    @Override // com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
        if (z16) {
            f64.o.j(f64.o.f226133a, 1L, 0L, null, 6, null);
            ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).ma();
            ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).ga();
            return;
        }
        Stack stack = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).f226135e;
        if (!stack.empty()) {
            stack.pop();
        }
        Stack stack2 = ((f64.r) ((s44.z0) bv4.n0.c(s44.z0.class))).f226136f;
        if (stack2.empty()) {
            return;
        }
        stack2.pop();
    }

    @Override // com.tencent.mm.ui.MMFragment
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
