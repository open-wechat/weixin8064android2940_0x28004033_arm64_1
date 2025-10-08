package com.tencent.xweb.debug;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.xwebsdk.R;
import gg5.w3;
import gg5.x;
import gg5.x3;
import wf5.h;
import wf5.l;

/* loaded from: classes6.dex */
public class FragmentLog extends HellAndroidXFragment {

    /* renamed from: d, reason: collision with root package name */
    public TextView f204238d;

    public FragmentLog(l lVar) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.xweb_debug_fragment_log, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.text_view_log);
        this.f204238d = textView;
        x xVar = w3.f247087a;
        SharedPreferences sharedPreferencesA = x3.a("UPDATELOG", true);
        textView.setText(sharedPreferencesA != null ? sharedPreferencesA.getString("log", "") : "");
        this.f204238d.setOnLongClickListener(new h(this));
        return viewInflate;
    }
}
