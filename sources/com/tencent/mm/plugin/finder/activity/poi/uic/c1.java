package com.tencent.mm.plugin.finder.activity.poi.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f96220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f1 f1Var) {
        super(0);
        this.f96220d = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        kw5 kw5Var = new kw5();
        f1 f1Var = this.f96220d;
        byte[] byteArrayExtra = f1Var.getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        FinderPoiFeedLoader finderPoiFeedLoaderA = FinderPoiFeedLoader.A.a(kw5Var, (144 & 2) != 0 ? 0L : 0L, (144 & 4) != 0 ? null : null, (144 & 8) != 0 ? null : null, (144 & 16) != 0 ? null : Integer.valueOf(f1Var.E3()), (144 & 32) == 0 ? null : null, (144 & 64) != 0 ? false : false, (144 & 128) != 0 ? "" : null);
        if (finderPoiFeedLoaderA != null) {
            return finderPoiFeedLoaderA;
        }
        AppCompatActivity activity = f1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return new FinderPoiFeedLoader(((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
    }
}
