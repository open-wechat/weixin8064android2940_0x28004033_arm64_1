package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class bh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hh f111343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(hh hhVar) {
        super(0);
        this.f111343d = hhVar;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        hh hhVar = this.f111343d;
        EditText editText = hhVar.f111982o;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        hhVar.setFansClubName(string);
        String fansClubName = hhVar.getFansClubName();
        boolean z16 = false;
        if (!(fansClubName == null || fansClubName.length() == 0) && !kotlin.jvm.internal.o.b(hhVar.getFansClubName(), hhVar.getLastFansClubName())) {
            z16 = true;
        }
        hhVar.d(z16);
        return oh5.f0.f319900a;
    }
}
