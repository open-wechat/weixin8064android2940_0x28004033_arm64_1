package qb2;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e4 f334284f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f334285g;

    public e2(int i16, int i17, e4 e4Var, Context context) {
        this.f334282d = i16;
        this.f334283e = i17;
        this.f334284f = e4Var;
        this.f334285g = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        String str = "qqmusic://qq.com/media/playSonglist?p=%7b%22song%22%3a%5b%7b%22type%22%3a%220%22%2c%22songid%22%3a%22" + this.f334282d + "%22%2c%22songmid%22%3a%22" + this.f334283e + "%22%7d%5d%2c%22action%22%3a%22play%22%7d&source=https%3a%2f%2fi.y.qq.com%2fv8%2fplaysong.html%3fADTAG%3dhz_nb_wxzhibo1";
        Uri uri = Uri.parse(str);
        e4 e4Var = this.f334284f;
        if (uri == null) {
            com.tencent.mm.sdk.platformtools.m2.s(e4Var.f334293d, "goQQMusic parse qq music action url fail, url %s", str);
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        Context context = this.f334285g;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant$goQQMusic$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant$goQQMusic$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "goQQMusic qqMusicActionUrl: %s", str);
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.a3[] a3VarArr = yc2.a3.f433734d;
        p0Var.df(3);
    }
}
