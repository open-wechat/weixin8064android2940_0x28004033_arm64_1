package com.tencent.mm.plugin.music.model.notification;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import da3.c1;
import dl.ik;
import java.util.List;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: c */
    public MMMusicPlayerService f141824c;

    /* renamed from: d */
    public NotificationManager f141825d;

    /* renamed from: e */
    public c1 f141826e;

    /* renamed from: g */
    public BroadcastReceiver f141828g;

    /* renamed from: a */
    public boolean f141822a = false;

    /* renamed from: b */
    public Bundle f141823b = null;

    /* renamed from: f */
    public final Runnable f141827f = new a(this);

    public static void b(View view, List list) {
        if (!(view instanceof ViewGroup)) {
            if (view instanceof TextView) {
                list.add((TextView) view);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                b(viewGroup.getChildAt(i16), list);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00e5 A[Catch: Exception -> 0x0125, TryCatch #0 {Exception -> 0x0125, blocks: (B:125:0x00b4, B:131:0x00c0, B:132:0x00e5, B:134:0x00fe, B:135:0x0109), top: B:209:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0109 A[Catch: Exception -> 0x0125, TRY_LEAVE, TryCatch #0 {Exception -> 0x0125, blocks: (B:125:0x00b4, B:131:0x00c0, B:132:0x00e5, B:134:0x00fe, B:135:0x0109), top: B:209:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x012d -> B:140:0x012e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Notification a(android.content.Context r22, ia3.a r23, boolean r24) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 836
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.music.model.notification.e.a(android.content.Context, ia3.a, boolean):android.app.Notification");
    }

    public void c(ia3.a aVar, int i16, boolean z16) {
        m2.j("MicroMsg.Music.MMMusicNotification", "sendMusicPlayerEvent action:%d", Integer.valueOf(i16));
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = i16;
        ikVar.f213159e = "";
        ikVar.f213156b = aVar.D0();
        ikVar.f213163i = "not from app brand appid";
        ikVar.f213160f = z16;
        musicPlayerEvent.b(Looper.getMainLooper());
    }
}
