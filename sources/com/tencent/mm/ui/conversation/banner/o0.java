package com.tencent.mm.ui.conversation.banner;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.gk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class o0 extends yp4.b implements View.OnClickListener {

    /* renamed from: m, reason: collision with root package name */
    public View f194655m;

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.cvz;
    }

    @Override // yp4.b
    public int d() {
        return 4;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f194655m = view.findViewById(R.id.aez);
        ImageView imageView = (ImageView) view.findViewById(R.id.f42526kh5);
        TextView textView = (TextView) view.findViewById(R.id.f42524kh3);
        View viewFindViewById = view.findViewById(R.id.close_icon);
        WeakReference weakReference = this.f438412g;
        imageView.setImageDrawable(gk.e((Context) weakReference.get(), R.raw.icons_filled_error, ((Context) weakReference.get()).getResources().getColor(R.color.f35373ac)));
        textView.setText(R.string.afd);
        view.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
    }

    @Override // yp4.b
    public boolean j() {
        boolean zO = j1.u().d().o(y2.USERINFO_STORAGE_PERMISSION_BANNER_1_CLOSED_FLAG_BOOLEAN_SYNC, false);
        WeakReference weakReference = this.f438412g;
        boolean z16 = u3.j.a((Activity) weakReference.get(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0 && s3.h.e((Activity) weakReference.get(), "android.permission.WRITE_EXTERNAL_STORAGE") && Environment.getExternalStorageDirectory().getAbsolutePath().toLowerCase().contains("appclone");
        LinearLayout linearLayout = this.f438413h;
        if (!zO && z16) {
            g();
            View view = this.f194655m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(linearLayout, arrayList2.toArray(), "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(linearLayout, "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (this.f438414i) {
            View view2 = this.f194655m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(linearLayout, arrayList4.toArray(), "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(linearLayout, "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "refreshAndReturnIsVisible", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return super.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.StoragePermissionBanner", "onClick, %d", Integer.valueOf(view.getId()));
        WeakReference weakReference = this.f438412g;
        Activity activity = (Activity) weakReference.get();
        if (view.getId() == R.id.close_icon) {
            e1.x(activity, activity.getString(R.string.afe), activity.getString(R.string.f46545yv), activity.getString(R.string.hhl), new n0(this));
            ql3.f.INSTANCE.idkeyStat(462L, 25L, 1L, true);
        } else {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga((Activity) weakReference.get(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 33, "", "");
            ql3.f.INSTANCE.idkeyStat(462L, 24L, 1L, true);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/StoragePermissionBanner", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
