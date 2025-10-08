package com.tencent.mm.plugin.finder.assist;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes7.dex */
public final class j7 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f96794a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tw4.h4 f96795b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderItem f96796c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.i f96797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f96798e;

    public j7(AppCompatActivity appCompatActivity, tw4.h4 h4Var, FinderItem finderItem, pp2.i iVar, di5.l lVar) {
        this.f96794a = appCompatActivity;
        this.f96795b = h4Var;
        this.f96796c = finderItem;
        this.f96797d = iVar;
        this.f96798e = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            r7 r7Var = r7.f97042a;
            AppCompatActivity appCompatActivity = this.f96794a;
            if (str == null) {
                str = "";
            }
            String str2 = this.f96795b.f367670z;
            kotlin.jvm.internal.o.f(str2, "getWebUrl(...)");
            r7.a(r7Var, appCompatActivity, str, str2, this.f96796c, this.f96797d, 6, this.f96798e);
        }
    }
}
