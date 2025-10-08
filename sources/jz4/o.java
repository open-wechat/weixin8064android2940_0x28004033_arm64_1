package jz4;

import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.chatting.component.pe;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import p53.j1;
import xp4.l3;

/* loaded from: classes.dex */
public class o extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a63.l f285242e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f285243f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f285244g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f285245h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeakReference f285246i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f285247m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, int i16, l3 l3Var, a63.l lVar, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f285247m = pVar;
        this.f285242e = lVar;
        this.f285243f = map;
        this.f285244g = bundle;
        this.f285245h = weakReference;
        this.f285246i = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        a63.l lVar;
        p pVar = this.f285247m;
        WeakReference weakReference = pVar.f1447d;
        if (weakReference != null && weakReference.get() != null) {
            pe peVar = (pe) ((a63.m) weakReference.get());
            peVar.getClass();
            if (view != null && (lVar = this.f285242e) != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(lVar.f1445a);
                peVar.j0(view, linkedList, lVar.f1446b);
            }
        }
        j1 j1Var = (j1) n0.c(j1.class);
        pVar.getClass();
        ((a63.e) j1Var).ga("link_revoke_qrcode", this.f285243f, this.f285244g, this.f285245h, this.f285246i);
    }
}
