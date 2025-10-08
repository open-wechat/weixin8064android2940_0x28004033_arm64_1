package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class bi extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ei f100525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f100526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(ei eiVar, String str) {
        super(1);
        this.f100525d = eiVar;
        this.f100526e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        th1 it = (th1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ei eiVar = this.f100525d;
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = eiVar.f100800d;
        if (zmVar != null) {
            String str = this.f100526e;
            if (str == null) {
                str = "";
            }
            Activity context = eiVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            zmVar.g0(it, (32 & 2) != 0 ? "" : str, 5, (32 & 8) != 0 ? null : ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3(), false, (32 & 32) != 0 ? "" : null);
        }
        return oh5.f0.f319900a;
    }
}
