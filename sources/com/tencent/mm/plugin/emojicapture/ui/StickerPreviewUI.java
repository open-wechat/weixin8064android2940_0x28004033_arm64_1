package com.tencent.mm.plugin.emojicapture.ui;

import android.os.Bundle;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import cv1.x;
import g70.f;
import h70.j;
import kotlin.Metadata;
import pp4.u;
import pu4.i;
import s35.n;
import tw4.a;
import v63.w;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/StickerPreviewUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerPreviewUI extends MMActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f93095h = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f93096e = "MicroMsg.StickerPreviewUI";

    /* renamed from: f, reason: collision with root package name */
    public String f93097f;

    /* renamed from: g, reason: collision with root package name */
    public StickerPreviewView f93098g;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.f34571n);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cvx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(R.anim.f34570m, -1);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(134217728);
        }
        setActionbarColor(0);
        updateBackBtn(getDrawable(R.raw.actionbar_icon_light_close));
        n.e(getWindow());
        setBackBtn(new x(this));
        setMMTitle(R.string.jk9);
        this.f93097f = getIntent().getStringExtra("sticker_url");
        w.d();
        StickerPreviewView stickerPreviewView = (StickerPreviewView) findViewById(R.id.nip);
        this.f93098g = stickerPreviewView;
        String str = this.f93097f;
        if (str != null && stickerPreviewView != null) {
            stickerPreviewView.setStickerUrl(str);
        }
        ((f) ((j) n0.c(j.class))).getClass();
        if (u.h(this, "android.permission.CAMERA")) {
            StickerPreviewView stickerPreviewView2 = this.f93098g;
            if (stickerPreviewView2 != null) {
                dn0.j.i(stickerPreviewView2.D, stickerPreviewView2.I, null, null, 6, null);
                return;
            }
            return;
        }
        m2.j(this.f93096e, "initOnCreateAfterConnected: no permission", null);
        ((f) ((j) n0.c(j.class))).Ca(1001, new cv1.w(this), "android.permission.CAMERA");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        StickerPreviewView stickerPreviewView = this.f93098g;
        if (stickerPreviewView != null) {
            i.f330806a.f(stickerPreviewView.K);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        StickerPreviewView stickerPreviewView = this.f93098g;
        if (stickerPreviewView != null) {
            stickerPreviewView.D.k();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        StickerPreviewView stickerPreviewView = this.f93098g;
        if (stickerPreviewView != null) {
            dn0.j.i(stickerPreviewView.D, stickerPreviewView.I, null, null, 6, null);
        }
    }
}
