package fr2;

import b10.b0;
import b10.c0;
import bv4.w;
import com.tencent.pigeon.settings.FlutterSettingCallback;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.y0;

@cv4.b
/* loaded from: classes9.dex */
public final class e extends w implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f232957d;

    public e() {
        y0.b();
        this.f232957d = new LinkedList();
    }

    public void aa() {
        Iterator it = this.f232957d.iterator();
        while (it.hasNext()) {
            FlutterSettingCallback flutterSettingCallback = ((gr2.b) ((b0) it.next())).f255493e;
            if (flutterSettingCallback != null) {
                flutterSettingCallback.updateAvatar(gr2.a.f255491d);
            }
        }
    }
}
