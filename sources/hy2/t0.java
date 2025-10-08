package hy2;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.GlobalAlertEvent;
import dl.ah;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f265678f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f265679g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f265680h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f265681i;

    public t0(String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        this.f265676d = str;
        this.f265677e = str2;
        this.f265678f = str3;
        this.f265679g = str4;
        this.f265680h = onClickListener;
        this.f265681i = onClickListener2;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlobalAlertEvent globalAlertEvent = new GlobalAlertEvent();
        vq4.b bVar = new vq4.b();
        bVar.f385524e = this.f265676d;
        bVar.f385525f = this.f265677e;
        bVar.f385526g = new LinkedList();
        vq4.a aVar = new vq4.a();
        aVar.f385521f = this.f265678f;
        bVar.f385526g.add(aVar);
        vq4.a aVar2 = new vq4.a();
        aVar2.f385521f = this.f265679g;
        bVar.f385526g.add(aVar2);
        ah ahVar = globalAlertEvent.f51771g;
        ahVar.f212318d = 1;
        ahVar.f212315a = bVar;
        ahVar.f212316b = this.f265680h;
        ahVar.f212317c = this.f265681i;
        globalAlertEvent.e();
    }
}
