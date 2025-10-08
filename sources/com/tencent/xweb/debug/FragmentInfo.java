package com.tencent.xweb.debug;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.xwebsdk.R;
import wf5.g;
import wf5.l;
import wf5.u;
import wf5.x;

/* loaded from: classes6.dex */
public class FragmentInfo extends HellAndroidXFragment {

    /* renamed from: d, reason: collision with root package name */
    public final l f204236d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f204237e;

    public FragmentInfo(l lVar) {
        this.f204236d = lVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.xweb_debug_fragment_info, viewGroup, false);
        this.f204237e = (TextView) viewInflate.findViewById(R.id.text_view_info);
        StringBuilder sb6 = new StringBuilder();
        l lVar = this.f204236d;
        sb6.append(x.c(lVar.getWebView()));
        sb6.append("\n");
        sb6.append(x.b(lVar.getWebView()));
        sb6.append("\n");
        sb6.append(u.d());
        this.f204237e.setText(sb6.toString());
        this.f204237e.setOnLongClickListener(new g(this));
        return viewInflate;
    }
}
