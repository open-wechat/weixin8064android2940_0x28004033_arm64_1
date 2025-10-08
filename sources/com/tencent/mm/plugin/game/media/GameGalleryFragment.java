package com.tencent.mm.plugin.game.media;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class GameGalleryFragment extends HellAndroidXFragment {

    /* renamed from: d, reason: collision with root package name */
    public View f131614d;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        m2.j("MicroMsg.GameGalleryFragment", "onCreateView", null);
        View view = this.f131614d;
        return view != null ? view : layoutInflater.inflate(0, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        m2.j("MicroMsg.GameGalleryFragment", "onViewCreated", null);
    }
}
