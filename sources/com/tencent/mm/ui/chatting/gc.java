package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.wework.api.IWWAPI;
import java.io.IOException;
import java.util.List;
import org.xml.sax.SAXException;

/* loaded from: classes7.dex */
public class gc implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f189569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f189570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f189571f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f189572g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ IWWAPI.WWAppType f189573h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f189574i;

    public gc(Context context, com.tencent.mm.storage.d3 d3Var, List list, boolean z16, IWWAPI.WWAppType wWAppType, int i16) {
        this.f189569d = context;
        this.f189570e = d3Var;
        this.f189571f = list;
        this.f189572g = z16;
        this.f189573h = wWAppType;
        this.f189574i = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws SAXException, IOException {
        dc.a(this.f189569d, this.f189570e, this.f189571f, this.f189572g, this.f189573h, this.f189574i);
    }
}
