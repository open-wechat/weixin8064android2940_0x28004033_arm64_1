package com.tencent.mm.plugin.sns.cover.edit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout;
import ki3.a;
import ki3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw3.g;
import lw3.r;
import lw3.t;
import ui3.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/edit/SnsCoverVideoEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SnsCoverVideoEditPluginLayout extends AutoRegisterPluginLayout {

    /* renamed from: o */
    public static final /* synthetic */ int f154186o = 0;

    /* renamed from: i */
    public final a f154187i;

    /* renamed from: m */
    public final r f154188m;

    /* renamed from: n */
    public final t f154189n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsCoverVideoEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.a37, (ViewGroup) this, true);
        e eVar = new e(this, "close-plugin");
        eVar.z(R.id.ckq, y.C);
        this.f154187i = eVar;
        this.f154188m = new r(this);
        new g(this);
        this.f154189n = new t(this);
        new e(this, "finish-plugin").z(R.id.cl0, y.f373248u1);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01fd  */
    @Override // ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout.l(ui3.y, android.os.Bundle):void");
    }
}
