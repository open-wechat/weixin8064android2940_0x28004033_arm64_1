package com.tencent.kinda.framework.kindalite;

import com.tencent.kinda.framework.kindalite.LiteEffect;
import com.tencent.kinda.framework.kindalite.LiteEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.j;
import oh5.l;
import ph5.b0;
import ph5.n0;
import ph5.p0;
import ph5.z;
import wk5.i0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteStateMachine;", "", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "event", "Loh5/l;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "reduce", "", "state", "Loh5/f0;", "reportUnexpectedEventInState", "dispatch", "target", TPReportKeys.PlayerStep.PLAYER_REASON, "", "transitionTo", "Lkotlin/Function0;", "sessionIdProvider", "Ldi5/a;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteEffects;", "effects", "Lcom/tencent/kinda/framework/kindalite/KindaLiteEffects;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "getCurrent", "()Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "current", "<init>", "(Ldi5/a;Lcom/tencent/kinda/framework/kindalite/KindaLiteEffects;)V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaLiteStateMachine {
    private static final String TAG = "KindaLiteUseCase";
    private final KindaLiteEffects effects;
    private final a sessionIdProvider;
    private KindaLiteAppState state;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KindaLiteAppState.values().length];
            try {
                iArr[KindaLiteAppState.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KindaLiteAppState.Starting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KindaLiteAppState.PendingStop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KindaLiteAppState.Running.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KindaLiteAppState.Paying.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KindaLiteAppState.PaySucceeded.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[KindaLiteAppState.Stopping.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[KindaLiteAppState.Stopped.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public KindaLiteStateMachine(a sessionIdProvider, KindaLiteEffects effects) {
        o.g(sessionIdProvider, "sessionIdProvider");
        o.g(effects, "effects");
        this.sessionIdProvider = sessionIdProvider;
        this.effects = effects;
        this.state = KindaLiteAppState.Idle;
    }

    private final l reduce(LiteEvent event) {
        KindaLiteAppState state = getState();
        int i16 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        p0 p0Var = p0.f327427d;
        switch (i16) {
            case 1:
                if (event instanceof LiteEvent.StartRequested) {
                    LiteEvent.StartRequested startRequested = (LiteEvent.StartRequested) event;
                    return new l(KindaLiteAppState.Starting, b0.c(new LiteEffect.StartLiteApp(startRequested.getUrl(), startRequested.getData())));
                }
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("Idle", event);
                return new l(state, p0Var);
            case 2:
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.PendingStop, p0Var);
                }
                if (o.b(event, LiteEvent.JsRunning.INSTANCE)) {
                    return new l(KindaLiteAppState.Running, b0.c(LiteEffect.InvokeOnLiteAppRunning.INSTANCE));
                }
                if (!o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE) && !o.b(event, LiteEvent.StartFailed.INSTANCE) && !o.b(event, LiteEvent.StartCancelled.INSTANCE)) {
                    reportUnexpectedEventInState("Starting", event);
                    return new l(state, p0Var);
                }
                return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
            case 3:
                if (!o.b(event, LiteEvent.JsRunning.INSTANCE) && !o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    if (!o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE) && !o.b(event, LiteEvent.StartFailed.INSTANCE) && !o.b(event, LiteEvent.StartCancelled.INSTANCE)) {
                        reportUnexpectedEventInState("PendingStop", event);
                        return new l(state, p0Var);
                    }
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                return new l(KindaLiteAppState.Stopping, b0.c(LiteEffect.PublishStop.INSTANCE));
            case 4:
                if (o.b(event, LiteEvent.JsRunning.INSTANCE)) {
                    return new l(KindaLiteAppState.Running, p0Var);
                }
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopping, b0.c(LiteEffect.PublishStop.INSTANCE));
                }
                if (o.b(event, LiteEvent.JsPaying.INSTANCE)) {
                    return new l(KindaLiteAppState.Paying, b0.c(LiteEffect.InvokeOnLiteAppPaying.INSTANCE));
                }
                if (o.b(event, LiteEvent.JsPaySucceeded.INSTANCE)) {
                    return new l(KindaLiteAppState.PaySucceeded, b0.c(LiteEffect.InvokeOnLiteAppPaySucceed.INSTANCE));
                }
                if (o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("Running", event);
                return new l(state, p0Var);
            case 5:
                if (o.b(event, LiteEvent.JsPaying.INSTANCE)) {
                    return new l(KindaLiteAppState.Paying, p0Var);
                }
                if (o.b(event, LiteEvent.JsRunning.INSTANCE)) {
                    return new l(KindaLiteAppState.Running, b0.c(LiteEffect.InvokeOnLiteAppRunning.INSTANCE));
                }
                if (o.b(event, LiteEvent.JsPaySucceeded.INSTANCE)) {
                    return new l(KindaLiteAppState.PaySucceeded, b0.c(LiteEffect.InvokeOnLiteAppPaySucceed.INSTANCE));
                }
                if (o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("Paying", event);
                return new l(state, p0Var);
            case 6:
                if (o.b(event, LiteEvent.JsPaySucceeded.INSTANCE)) {
                    return new l(KindaLiteAppState.PaySucceeded, p0Var);
                }
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopping, b0.c(LiteEffect.PublishStop.INSTANCE));
                }
                if (o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("PaySucceeded", event);
                return new l(state, p0Var);
            case 7:
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopping, b0.c(LiteEffect.PublishStop.INSTANCE));
                }
                if (o.b(event, LiteEvent.LiteAppDestroyed.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("Stopping", event);
                return new l(state, p0Var);
            case 8:
                if (o.b(event, LiteEvent.StopRequested.INSTANCE)) {
                    return new l(KindaLiteAppState.Stopped, b0.c(LiteEffect.InvokeOnLiteAppStopped.INSTANCE));
                }
                reportUnexpectedEventInState("Stopped", event);
                return new l(state, p0Var);
            default:
                throw new j();
        }
    }

    private final void reportUnexpectedEventInState(String str, LiteEvent liteEvent) {
        String str2 = str + " state: unexpected event " + liteEvent + " ignore";
        m2.e("KindaLiteUseCase", str2, null);
        String[] strArr = new String[26];
        int i16 = 0;
        while (true) {
            if (i16 >= 26) {
                break;
            }
            strArr[i16] = "";
            i16++;
        }
        String str3 = (String) this.sessionIdProvider.invoke();
        strArr[0] = str3 != null ? str3 : "";
        strArr[11] = "38";
        strArr[25] = i0.s(str2, ',', ';', false, 4, null);
        g0.INSTANCE.kvStat(35075, z.Y(strArr, ",", null, null, 0, null, null, 62, null));
    }

    public final void dispatch(LiteEvent event) {
        o.g(event, "event");
        KindaLiteAppState state = getState();
        m2.j("KindaLiteUseCase", "dispatch event=" + event + " current=" + state + " sessionId=" + ((String) this.sessionIdProvider.invoke()), null);
        l lVarReduce = reduce(event);
        KindaLiteAppState kindaLiteAppState = (KindaLiteAppState) lVarReduce.f319907d;
        List<LiteEffect> list = (List) lVarReduce.f319908e;
        m2.j("KindaLiteUseCase", "reduced target=" + kindaLiteAppState + " effects=" + n0.e0(list, null, null, null, 0, null, null, 63, null), null);
        if (!(kindaLiteAppState != getState() ? transitionTo(kindaLiteAppState, "dispatch(" + event + ')') : true)) {
            m2.s("KindaLiteUseCase", "dispatch abort due to transition failure; event=" + event + " current=" + state + " target=" + kindaLiteAppState, null);
            return;
        }
        for (LiteEffect liteEffect : list) {
            if (liteEffect instanceof LiteEffect.StartLiteApp) {
                LiteEffect.StartLiteApp startLiteApp = (LiteEffect.StartLiteApp) liteEffect;
                this.effects.effectStartLiteApp(startLiteApp.getUrl(), startLiteApp.getData());
            } else if (o.b(liteEffect, LiteEffect.PublishStop.INSTANCE)) {
                this.effects.effectPublishStop();
            } else if (o.b(liteEffect, LiteEffect.InvokeOnLiteAppStopped.INSTANCE)) {
                this.effects.effectOnLiteAppStopped();
            } else if (o.b(liteEffect, LiteEffect.InvokeOnLiteAppRunning.INSTANCE)) {
                this.effects.effectOnLiteAppRunning();
            } else if (o.b(liteEffect, LiteEffect.InvokeOnLiteAppPaying.INSTANCE)) {
                this.effects.effectOnLiteAppPaying();
            } else if (o.b(liteEffect, LiteEffect.InvokeOnLiteAppPaySucceed.INSTANCE)) {
                this.effects.effectOnLiteAppPaySucceed();
            }
        }
    }

    /* renamed from: getCurrent, reason: from getter */
    public final KindaLiteAppState getState() {
        return this.state;
    }

    public final boolean transitionTo(KindaLiteAppState target, String reason) {
        o.g(target, "target");
        o.g(reason, "reason");
        KindaLiteAppState kindaLiteAppState = this.state;
        if (kindaLiteAppState == target) {
            m2.j("KindaLiteUseCase", "noop transition: " + kindaLiteAppState + " -> " + target + ", reason: " + reason, null);
            return true;
        }
        m2.j("KindaLiteUseCase", "state transition: " + kindaLiteAppState + " -> " + target + ", reason: " + reason, null);
        this.state = target;
        return true;
    }
}
