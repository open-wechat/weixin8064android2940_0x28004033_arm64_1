package com.tencent.mm.plugin.profile.ui.tab.list;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileErrorFragment;", "Lcom/tencent/mm/plugin/profile/ui/tab/list/BaseBizProfileFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BizProfileErrorFragment extends BaseBizProfileFragment {

    /* renamed from: i, reason: collision with root package name */
    public String f145270i;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Exception {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.a17, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.amq);
        o.f(viewFindViewById, "findViewById(...)");
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewFindViewById;
        x xVar = (x) n0.c(x.class);
        Context context = mMNeat7extView.getContext();
        String str = this.f145270i;
        if (str == null) {
            o.o(OpenSDKTool4Assistant.EXTRA_ERROR_MSG);
            throw null;
        }
        mMNeat7extView.b(((e) xVar).Sa(context, str, (int) mMNeat7extView.getTextSize()));
        return viewInflate;
    }
}
