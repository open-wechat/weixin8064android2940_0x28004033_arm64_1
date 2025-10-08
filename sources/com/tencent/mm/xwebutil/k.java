package com.tencent.mm.xwebutil;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f201470d;

    public k(String str) {
        this.f201470d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/xwebutil/XWebAudioPlayerLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "playBtn pause or start error: " + th6.getMessage(), null);
            q.d("playBtn pause or start error ", th6);
        }
        if (!q.b(this.f201470d)) {
            m2.e("XFilesAudioPlayerLogic", "playBtn onClick, sCurrentParams invalid", null);
            ie0.a.h(this, "com/tencent/mm/xwebutil/XWebAudioPlayerLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ITPPlayer iTPPlayer = q.f201492a.f201502h;
        if (iTPPlayer == null) {
            m2.e("XFilesAudioPlayerLogic", "playBtn onClick, tpPlayer invalid", null);
            ie0.a.h(this, "com/tencent/mm/xwebutil/XWebAudioPlayerLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (iTPPlayer.getCurrentState() == 5) {
            m2.j("XFilesAudioPlayerLogic", "playBtn onClick, try pause", null);
            iTPPlayer.pause();
        } else {
            m2.j("XFilesAudioPlayerLogic", "playBtn onClick, try start", null);
            r rVar = q.f201492a;
            q.e(iTPPlayer, rVar.f201498d, rVar.f201499e, rVar.f201503i, rVar.f201501g, -1);
        }
        ie0.a.h(this, "com/tencent/mm/xwebutil/XWebAudioPlayerLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
