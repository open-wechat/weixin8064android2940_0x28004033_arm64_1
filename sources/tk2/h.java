package tk2;

import android.content.Intent;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ShellExecEvent;
import com.tencent.mm.plugin.finder.shell.FinderShellInit$listener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import dl.lu;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.o;
import tk2.h;
import vs4.c;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f365182a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final FinderShellInit$listener$1 f365183b;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.shell.FinderShellInit$listener$1] */
    static {
        final b0 b0Var = b0.f50648d;
        f365183b = new IListener<ShellExecEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.shell.FinderShellInit$listener$1
            {
                this.__eventId = -2024436119;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ShellExecEvent event = (ShellExecEvent) iEvent;
                o.g(event, "event");
                if (!c.a()) {
                    return true;
                }
                lu luVar = event.f52119g;
                if (!o.b(luVar.f213543b, "wechat.shell.FINDER_SHELL")) {
                    return true;
                }
                String stringExtra = luVar.f213542a.getStringExtra("cmd");
                String lowerCase = null;
                m2.j("Finder.Shell", "get cmd " + stringExtra, null);
                HashMap map = h.f365182a;
                if (stringExtra != null) {
                    Locale locale = Locale.getDefault();
                    o.f(locale, "getDefault(...)");
                    lowerCase = stringExtra.toLowerCase(locale);
                    o.f(lowerCase, "toLowerCase(...)");
                }
                l lVar = (l) map.get(lowerCase);
                if (lVar == null) {
                    return true;
                }
                Intent intent = luVar.f213542a;
                o.f(intent, "intent");
                lVar.invoke(intent);
                return true;
            }
        };
    }
}
