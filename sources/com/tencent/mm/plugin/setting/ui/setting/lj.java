package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes.dex */
public final class lj implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f151782d;

    /* renamed from: e, reason: collision with root package name */
    public final String f151783e;

    /* renamed from: f, reason: collision with root package name */
    public final String f151784f;

    public lj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI, String title, String desc, String time) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(time, "time");
        this.f151782d = title;
        this.f151783e = desc;
        this.f151784f = time;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
