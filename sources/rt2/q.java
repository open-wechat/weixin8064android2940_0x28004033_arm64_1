package rt2;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class q extends c {

    /* renamed from: f */
    public final String f349516f;

    /* renamed from: g */
    public View f349517g;

    /* renamed from: h */
    public int f349518h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349516f = "MicroMsg.AlbumQueryPermissionUIC";
    }

    public final void L3() {
        boolean zAa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).aa(getContext());
        String str = this.f349516f;
        m2.j(str, "checkBottomPermissionTipsForOnlyCanShowMediaPart: needShow=" + zAa, null);
        if (!zAa) {
            View view = this.f349517g;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f349517g == null) {
            m2.j(str, "init bottomGuidePermissionTipsView", null);
            ViewStub viewStub = (ViewStub) findViewById(R.id.s_2);
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.b44);
                View viewInflate = viewStub.inflate();
                this.f349517g = viewInflate;
                if (viewInflate != null) {
                    viewInflate.setOnClickListener(new p(this));
                }
            }
        }
        int i16 = this.f349518h;
        if (i16 != 0) {
            this.f349518h = i16;
            View view2 = this.f349517g;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = i16;
                view2.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.f349517g;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "checkBottomPermissionTipsForOnlyCanShowMediaPart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean M3(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            r1 = 0
            r2 = 34
            java.lang.Class<h70.j> r3 = h70.j.class
            r4 = 1
            if (r7 == r4) goto L42
            r5 = 2
            if (r7 == r5) goto L12
            boolean r7 = r6.O3()
            goto L73
        L12:
            bv4.m r7 = bv4.n0.c(r3)
            h70.j r7 = (h70.j) r7
            android.app.Activity r3 = r6.getContext()
            g70.f r7 = (g70.f) r7
            r7.getClass()
            if (r3 != 0) goto L25
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L25:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 >= r2) goto L2a
            goto L72
        L2a:
            android.content.pm.ApplicationInfo r7 = r3.getApplicationInfo()
            int r7 = r7.targetSdkVersion
            if (r7 >= r2) goto L33
            goto L72
        L33:
            int r7 = u3.j.a(r3, r0)
            if (r7 != 0) goto L72
            java.lang.String r7 = "android.permission.READ_MEDIA_VIDEO"
            int r7 = u3.j.a(r3, r7)
            if (r7 == 0) goto L72
            goto L71
        L42:
            bv4.m r7 = bv4.n0.c(r3)
            h70.j r7 = (h70.j) r7
            android.app.Activity r3 = r6.getContext()
            g70.f r7 = (g70.f) r7
            r7.getClass()
            if (r3 != 0) goto L55
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L55:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 >= r2) goto L5a
            goto L72
        L5a:
            android.content.pm.ApplicationInfo r7 = r3.getApplicationInfo()
            int r7 = r7.targetSdkVersion
            if (r7 >= r2) goto L63
            goto L72
        L63:
            int r7 = u3.j.a(r3, r0)
            if (r7 != 0) goto L72
            java.lang.String r7 = "android.permission.READ_MEDIA_IMAGES"
            int r7 = u3.j.a(r3, r7)
            if (r7 == 0) goto L72
        L71:
            r1 = r4
        L72:
            r7 = r1
        L73:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rt2.q.M3(int):boolean");
    }

    public final void N3() throws Throwable {
        AppCompatActivity activity = getActivity();
        AlbumPreviewUI albumPreviewUI = activity instanceof AlbumPreviewUI ? (AlbumPreviewUI) activity : null;
        if (albumPreviewUI != null) {
            boolean zG7 = albumPreviewUI.g7();
            String str = this.f349516f;
            if (!zG7) {
                m2.j(str, "checkPermissionAndQuery: not hadMediaStorage", null);
                albumPreviewUI.w7(Boolean.TRUE);
                return;
            }
            m2.j(str, "checkPermissionAndQuery: hadMediaStorage", null);
            ImageFolderMgrView imageFolderMgrView = (ImageFolderMgrView) findViewById(R.id.h9a);
            albumPreviewUI.u7(imageFolderMgrView != null ? imageFolderMgrView.c(0) : null);
            m2.j("MicroMsg.AlbumPreviewUI", "showGalleryAfterPermissionRequestSuccess: ", null);
            albumPreviewUI.h7();
            albumPreviewUI.s7();
            ft2.p0.j().d();
            albumPreviewUI.r7();
        }
    }

    public final boolean O3() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity context = getContext();
        ((g70.f) jVar).getClass();
        return yn.e.b(context);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Throwable {
        if (!O3()) {
            View view = this.f349517g;
            if (view != null && view.getVisibility() == 0) {
                View view2 = this.f349517g;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                N3();
                return;
            }
        }
        if (findViewById(R.id.kcc).getVisibility() == 0) {
            N3();
        }
    }
}
