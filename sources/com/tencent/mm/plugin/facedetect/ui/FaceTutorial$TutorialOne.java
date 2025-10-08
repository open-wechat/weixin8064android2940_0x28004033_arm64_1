package com.tencent.mm.plugin.facedetect.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.sdk.platformtools.m2;
import nz1.b0;

/* loaded from: classes3.dex */
public class FaceTutorial$TutorialOne extends HellAndroidXFragment {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f94553e = 0;

    /* renamed from: d, reason: collision with root package name */
    public View f94554d;

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.FaceTutorialUI.TutorialTwo", "carson: onCreate", null);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        m2.j("MicroMsg.FaceTutorialUI.TutorialTwo", "carson: onCreateView()", null);
        View viewInflate = layoutInflater.inflate(R.layout.aak, viewGroup, false);
        this.f94554d = viewInflate;
        ((Button) viewInflate.findViewById(R.id.doo)).setOnClickListener(new b0(this));
        return this.f94554d;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.FaceTutorialUI.TutorialTwo", "hy: TutorialTwo onDestroy", null);
    }
}
