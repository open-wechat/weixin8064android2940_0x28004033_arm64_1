package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.app.Dialog;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import dl.hq;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f178085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f178087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Dialog f178088g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f178089h;

    public w(NoteEditorUI noteEditorUI, i8 i8Var, String str, String str2, Dialog dialog) {
        this.f178089h = noteEditorUI;
        this.f178085d = i8Var;
        this.f178086e = str;
        this.f178087f = str2;
        this.f178088g = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 4;
        hqVar.f213071l = this.f178085d;
        hqVar.f213065f = this.f178086e;
        hqVar.f213066g = this.f178087f;
        recordOperationEvent.e();
        x3.h(new v(this));
    }

    public String toString() {
        return super.toString() + "|onActivityResult";
    }
}
