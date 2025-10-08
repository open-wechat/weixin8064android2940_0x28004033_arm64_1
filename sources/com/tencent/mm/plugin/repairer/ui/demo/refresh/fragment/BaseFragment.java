package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BaseFragment extends HellAndroidXFragment {

    /* renamed from: d */
    public final List f148745d = new ArrayList();

    /* renamed from: e */
    public WxRefreshLayout f148746e;

    public static /* synthetic */ void O(BaseFragment baseFragment, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: down");
        }
        if ((i17 & 1) != 0) {
            i16 = 19;
        }
        baseFragment.N(i16);
    }

    public void N(int i16) {
        List list = this.f148745d;
        ((ArrayList) list).clear();
        if (i16 >= 0) {
            int i17 = 0;
            while (true) {
                ((ArrayList) list).add("\u6d4b\u8bd5\u6570\u636e" + i17);
                if (i17 == i16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        U();
    }

    public final WxRefreshLayout P() {
        WxRefreshLayout wxRefreshLayout = this.f148746e;
        if (wxRefreshLayout != null) {
            return wxRefreshLayout;
        }
        o.o("refreshLayout");
        throw null;
    }

    public abstract void S();

    public abstract void T(View view);

    public void U() {
    }

    public void V() {
        List list = this.f148745d;
        int size = ((ArrayList) list).size();
        int i16 = size + 10;
        while (size < i16) {
            ((ArrayList) list).add("\u6d4b\u8bd5\u6570\u636e" + size);
            size++;
        }
        U();
    }

    public abstract int getLayoutId();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(getLayoutId(), (ViewGroup) null);
        o.d(viewInflate);
        T(viewInflate);
        S();
        return viewInflate;
    }
}
