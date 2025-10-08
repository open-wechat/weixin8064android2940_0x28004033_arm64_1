package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import g70.f;
import h70.j;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp4.u;
import tw4.e1;
import uh3.y;
import ui3.c1;
import ui3.d1;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\t\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordCheckAudioPermissionPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseScopePluginLayout;", "", "i", "Z", "getCheckAudioPermission", "()Z", "setCheckAudioPermission", "(Z)V", "checkAudioPermission", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class RecordCheckAudioPermissionPluginLayout extends BaseScopePluginLayout {

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean checkAudioPermission;

    /* renamed from: m, reason: collision with root package name */
    public RecordConfigProvider f146610m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordCheckAudioPermissionPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    public abstract void A(boolean z16);

    public final boolean getCheckAudioPermission() {
        return this.checkAudioPermission;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.f146610m = configProvider;
        if (!(this instanceof MediaTabCameraKitPluginLayout)) {
            z();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        m2.j("MicroMsg.RecordCheckAudioPermissionPluginLayout", "onRequestPermissionsResult requestCode:" + i16 + " permissions:" + permissions + " grantResults:" + grantResults, null);
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 80) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                A(true);
            } else {
                e1.B(getContext(), a.r(getContext(), R.string.hss), a.r(getContext(), R.string.hsu), a.r(getContext(), R.string.hst), a.r(getContext(), R.string.hsr), false, new c1(this), new d1(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        super.onResume();
        if (this.checkAudioPermission || !(!(this instanceof MediaTabCameraKitPluginLayout))) {
            RecordConfigProvider recordConfigProvider = this.f146610m;
            if (recordConfigProvider != null ? o.b(recordConfigProvider.f146468t, Boolean.TRUE) : false) {
                j jVar = (j) n0.c(j.class);
                Context context = getContext();
                o.e(context, "null cannot be cast to non-null type android.app.Activity");
                ((f) jVar).getClass();
                A(u.h((Activity) context, "android.permission.RECORD_AUDIO"));
            }
        }
    }

    public final void setCheckAudioPermission(boolean z16) {
        this.checkAudioPermission = z16;
    }

    public boolean z() {
        RecordConfigProvider recordConfigProvider = this.f146610m;
        if (recordConfigProvider != null ? o.b(recordConfigProvider.f146468t, Boolean.FALSE) : false) {
            m2.j("MicroMsg.RecordPluginLayout", "jump check audio permission", null);
            return true;
        }
        j jVar = (j) n0.c(j.class);
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((f) jVar).getClass();
        boolean zA = u.a((Activity) context, "android.permission.RECORD_AUDIO", 80, "", "");
        m2.j("MicroMsg.RecordCheckAudioPermissionPluginLayout", "checkAudioPermission " + zA + " !", null);
        return zA;
    }
}
