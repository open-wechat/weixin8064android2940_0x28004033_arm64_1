package xq0;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jr0.v f426455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jr0.v f426456f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(ShootComposingPluginLayout shootComposingPluginLayout, jr0.v vVar, jr0.v vVar2, Continuation continuation) {
        super(2, continuation);
        this.f426454d = shootComposingPluginLayout;
        this.f426455e = vVar;
        this.f426456f = vVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j7(this.f426454d, this.f426455e, this.f426456f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j7 j7Var = (j7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426454d;
        ConstraintLayout rootView = shootComposingPluginLayout.getRootView();
        jr0.v vVar = this.f426455e;
        switch (vVar.ordinal()) {
            case 0:
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 16:
            case 17:
                z16 = true;
                break;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 13:
            case 14:
            case 15:
                z16 = false;
                break;
            default:
                throw new oh5.j();
        }
        rootView.setEnabled(z16);
        if (ph5.c0.i(jr0.v.f282944f, jr0.v.f282951p, jr0.v.f282949n).contains(vVar)) {
            shootComposingPluginLayout.getSideToolbar().setEnabled(true);
            MapExpandKt.visitChild(shootComposingPluginLayout.getSideToolbar(), h7.f426406d);
            shootComposingPluginLayout.getSideToolbar().setAlpha(1.0f);
        } else {
            shootComposingPluginLayout.getSideToolbar().setEnabled(false);
            MapExpandKt.visitChild(shootComposingPluginLayout.getSideToolbar(), i7.f426436d);
            shootComposingPluginLayout.getSideToolbar().setAlpha(0.7f);
        }
        int iOrdinal = vVar.ordinal();
        if (iOrdinal == 2 || iOrdinal == 7) {
            q2 q2Var = (q2) shootComposingPluginLayout.getMusicTipsPlugin();
            q2Var.d().setEnabled(true);
            if (q2Var.f426645m == 0) {
                q2Var.d().animate().cancel();
                q2Var.d().animate().alpha(1.0f).setDuration(300L).start();
            }
            shootComposingPluginLayout.getMaterialImportUIPlugin().b();
            shootComposingPluginLayout.getFavoritePlugin().e(true);
        } else {
            ((q2) shootComposingPluginLayout.getMusicTipsPlugin()).a();
            shootComposingPluginLayout.getMaterialImportUIPlugin().a();
            shootComposingPluginLayout.getFavoritePlugin().e(false);
        }
        jr0.v vVar2 = jr0.v.f282954s;
        if (this.f426456f == vVar2) {
            shootComposingPluginLayout.getRecordPlugin().b(false);
            shootComposingPluginLayout.getRecordPlugin().reset();
            shootComposingPluginLayout.getRecordPlugin().b(true);
            shootComposingPluginLayout.getRecordTimePlugin().b();
        }
        if (vVar == vVar2) {
            RecordButton recordButton = shootComposingPluginLayout.getRecordPlugin().f426373g;
            recordButton.setContentDescription(is4.a.r(recordButton.getContext(), R.string.mct));
        } else {
            RecordButton recordButton2 = shootComposingPluginLayout.getRecordPlugin().f426373g;
            recordButton2.setContentDescription(is4.a.r(recordButton2.getContext(), R.string.mcs));
        }
        switch (vVar.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 13:
            case 14:
            case 15:
            case 16:
                shootComposingPluginLayout.getRecordPlugin().a();
                MoreTemplateFakeView moreTemplateFakeView = shootComposingPluginLayout.Q;
                if (moreTemplateFakeView != null) {
                    moreTemplateFakeView.setEnabled(false);
                    moreTemplateFakeView.setAlpha(0.7f);
                    break;
                }
                break;
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 17:
                g3 recordPlugin = shootComposingPluginLayout.getRecordPlugin();
                recordPlugin.f426370d.setEnabled(true);
                RecordButton recordButton3 = recordPlugin.f426373g;
                recordButton3.setTouchEnable(true);
                recordButton3.setAlpha(1.0f);
                MoreTemplateFakeView moreTemplateFakeView2 = shootComposingPluginLayout.Q;
                if (moreTemplateFakeView2 != null) {
                    moreTemplateFakeView2.setEnabled(true);
                    moreTemplateFakeView2.setAlpha(1.0f);
                    break;
                }
                break;
        }
        return oh5.f0.f319900a;
    }
}
