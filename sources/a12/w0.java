package a12;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f544e;

    public w0(FavVideoView favVideoView, String str) {
        this.f544e = favVideoView;
        this.f543d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        FavVideoView favVideoView = this.f544e;
        i1.e(favVideoView.getContext(), intent, new r6(this.f543d), "video/*", false);
        try {
            Context context = favVideoView.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/fav/ui/widget/FavVideoView$7", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            m2.e(favVideoView.f95881d, "startActivity fail, activity not found", null);
            e1.i(favVideoView.getContext(), R.string.cbm, R.string.cbn);
        }
    }
}
