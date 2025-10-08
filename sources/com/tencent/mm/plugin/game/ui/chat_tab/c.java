package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class c extends androidx.fragment.app.y1 {

    /* renamed from: i, reason: collision with root package name */
    public final Context f132806i;

    /* renamed from: m, reason: collision with root package name */
    public final List f132807m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, FragmentManager fm6) {
        super(fm6, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fm6, "fm");
        this.f132806i = context;
        this.f132807m = new ArrayList();
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return ((ArrayList) this.f132807m).size();
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return (Fragment) ((ArrayList) this.f132807m).get(i16);
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        return this.f132806i.getResources().getString(d.f132818a[i16].intValue());
    }
}
