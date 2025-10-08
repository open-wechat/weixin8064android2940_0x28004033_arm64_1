package com.tencent.mm.plugin.profile.ui.tab.list;

import android.view.View;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.v;
import ig3.a;
import ig3.b;
import ig3.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.l4;
import wq4.hk;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/list/BaseBizProfileFragment;", "Landroidx/fragment/app/Fragment;", "Lpp2/l4;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class BaseBizProfileFragment extends HellAndroidXFragment implements l4 {

    /* renamed from: d, reason: collision with root package name */
    public BizProfileDataFetcher f145265d;

    /* renamed from: e, reason: collision with root package name */
    public hk f145266e;

    /* renamed from: f, reason: collision with root package name */
    public v f145267f;

    /* renamed from: g, reason: collision with root package name */
    public final g f145268g = h.a(new c(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f145269h = h.a(new b(this));

    public BaseBizProfileFragment() {
        h.a(new a(this));
    }

    @Override // pp2.l4
    public boolean B() {
        return this instanceof BizProfileTabVideoFragment;
    }

    @Override // pp2.l4
    public void D() {
    }

    public View N() {
        Object value = ((n) this.f145268g).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final hk O() {
        hk hkVar = this.f145266e;
        if (hkVar != null) {
            return hkVar;
        }
        o.o("mBizProfileResp");
        throw null;
    }

    public final BizProfileDataFetcher P() {
        BizProfileDataFetcher bizProfileDataFetcher = this.f145265d;
        if (bizProfileDataFetcher != null) {
            return bizProfileDataFetcher;
        }
        o.o("mDataFetcher");
        throw null;
    }
}
