package com.tencent.mm.plugin.component.editor;

import android.view.View;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s3;
import java.util.ArrayList;
import wq4.zk0;

/* loaded from: classes13.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecogQBarOfImageFileResultEvent f91165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f91167f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f91168g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91169h;

    public l0(EditorImageUI editorImageUI, RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent, String str, int i16, int i17) {
        this.f91169h = editorImageUI;
        this.f91165d = recogQBarOfImageFileResultEvent;
        this.f91166e = str;
        this.f91167f = i16;
        this.f91168g = i17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/EditorImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.Editor.EditorImageUI", "request deal QBAR string", null);
        EditorImageUI editorImageUI = this.f91169h;
        if (editorImageUI.f91064o.i()) {
            editorImageUI.f91064o.t();
        }
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = this.f91165d;
        if (recogQBarOfImageFileResultEvent == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = editorImageUI;
        s3Var.f214053a = this.f91166e;
        s3Var.f214055c = this.f91167f;
        s3Var.f214057e = 8;
        int selectedItemPosition = editorImageUI.f91059g.getSelectedItemPosition();
        if (-1 == selectedItemPosition) {
            m2.s("MicroMsg.Editor.EditorImageUI", "error position", null);
        } else {
            zk0 zk0Var = ((qp1.c) editorImageUI.f91060h.getItem(selectedItemPosition)).f338710m;
            if (zk0Var != null) {
                s3Var.f214062j = zk0Var.f416107s;
                s3Var.f214063k = zk0Var.f416111u;
            }
        }
        s3Var.f214056d = this.f91168g;
        s3Var.f214065m = recogQBarOfImageFileResultEvent.f52010g.f212846a;
        s3Var.f214067o = true;
        if (editorImageUI.getIntent() != null) {
            s3Var.f214064l = editorImageUI.getIntent().getBundleExtra("_stat_obj");
        }
        dealQBarStrEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/EditorImageUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
