package com.tencent.mm.ui.widget.snackbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f {

    /* renamed from: a */
    public final i f199055a;

    /* renamed from: b */
    public final Context f199056b;

    /* renamed from: c */
    public String f199057c;

    /* renamed from: d */
    public int f199058d = 3500;

    /* renamed from: e */
    public View f199059e;

    public f(Activity activity) {
        this.f199056b = activity.getApplicationContext();
        this.f199055a = new i(activity, 0);
    }

    public i a() throws Resources.NotFoundException {
        Snack snack = new Snack(this.f199057c, null, 0, null, this.f199058d, this.f199056b.getResources().getColor(R.color.aaq), 0, this.f199059e);
        i iVar = this.f199055a;
        SnackContainer snackContainer = iVar.f199060a;
        if (snackContainer != null) {
            View view = iVar.f199061b;
            h hVar = iVar.f199062c;
            if (view.getParent() != null && view.getParent() != snackContainer) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            n nVar = new n(snack, view, hVar, null);
            LinkedList linkedList = (LinkedList) snackContainer.f199047d;
            linkedList.offer(nVar);
            if (linkedList.size() == 1) {
                snackContainer.b(nVar, false);
            }
        }
        return iVar;
    }

    public f(Context context, View view) {
        this.f199056b = context;
        this.f199055a = new i(context, view, 0);
    }
}
