package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class qo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f127521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        super(0);
        this.f127521d = finderImmersiveImageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f127521d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        if (finderItem == null) {
            finderItem = new FinderItem();
        }
        return (sf2.c1) dl2.t.f214868a.p(finderItem);
    }
}
