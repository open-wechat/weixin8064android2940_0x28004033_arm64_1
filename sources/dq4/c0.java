package dq4;

import android.content.res.Resources;
import com.tencent.mm.pluginsdk.ui.preference.SnsPreference;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f215560d;

    /* renamed from: e */
    public final /* synthetic */ d0 f215561e;

    public c0(d0 d0Var, LinkedList linkedList) {
        this.f215561e = d0Var;
        this.f215560d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        d0 d0Var = this.f215561e;
        ((LinkedList) d0Var.f215573e.Y).clear();
        ((LinkedList) d0Var.f215573e.Y).addAll(this.f215560d);
        SnsPreference snsPreference = d0Var.f215573e;
        snsPreference.V(snsPreference.Y);
    }
}
