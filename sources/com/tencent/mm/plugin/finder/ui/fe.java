package com.tencent.mm.plugin.finder.ui;

import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class fe implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121551d;

    public fe(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121551d = finderSelectCoverUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        FinderSelectCoverUI finderSelectCoverUI = this.f121551d;
        finderSelectCoverUI.D1 = true;
        finderSelectCoverUI.getIntent().putExtra("cover_time_ms", finderSelectCoverUI.getIntent().getLongExtra("key_other_cover_time_ms", 0L));
        finderSelectCoverUI.getIntent().putExtra("key_full_cover_path", finderSelectCoverUI.getIntent().getStringExtra("key_other_full_cover_path"));
        int intExtra = finderSelectCoverUI.getIntent().getIntExtra("key_other_cover_select_source", 0);
        finderSelectCoverUI.getIntent().putExtra("key_cover_select_source", intExtra);
        finderSelectCoverUI.getIntent().removeExtra("cover_crop_model");
        finderSelectCoverUI.getIntent().removeExtra("cover_word_info_wrap");
        finderSelectCoverUI.B1 = qc.f122008f;
        finderSelectCoverUI.l7(intExtra, true);
    }
}
