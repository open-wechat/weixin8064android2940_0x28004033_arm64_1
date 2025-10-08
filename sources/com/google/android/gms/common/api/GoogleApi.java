package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.zzad;
import com.google.android.gms.common.api.internal.zzbo;
import com.google.android.gms.common.api.internal.zzby;
import com.google.android.gms.common.api.internal.zzh;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;

/* loaded from: classes11.dex */
public class GoogleApi<O extends Api.ApiOptions> {
    private final Api<O> mApi;
    private final Context mContext;
    private final int mId;
    private final O zzcl;
    private final zzh<O> zzcm;
    private final Looper zzcn;
    private final GoogleApiClient zzco;
    private final StatusExceptionMapper zzcp;
    protected final GoogleApiManager zzcq;

    public static class Settings {
        public static final Settings DEFAULT_SETTINGS = new Builder().build();
        public final StatusExceptionMapper zzcr;
        public final Looper zzcs;

        public static class Builder {
            private Looper zzcn;
            private StatusExceptionMapper zzcp;

            public Settings build() {
                if (this.zzcp == null) {
                    this.zzcp = new ApiExceptionMapper();
                }
                if (this.zzcn == null) {
                    this.zzcn = Looper.getMainLooper();
                }
                return new Settings(this.zzcp, this.zzcn);
            }

            public Builder setLooper(Looper looper) {
                Preconditions.checkNotNull(looper, "Looper must not be null.");
                this.zzcn = looper;
                return this;
            }

            public Builder setMapper(StatusExceptionMapper statusExceptionMapper) {
                Preconditions.checkNotNull(statusExceptionMapper, "StatusExceptionMapper must not be null.");
                this.zzcp = statusExceptionMapper;
                return this;
            }
        }

        private Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.zzcr = statusExceptionMapper;
            this.zzcs = looper;
        }

        public /* synthetic */ Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper, zzb zzbVar) {
            this(statusExceptionMapper, null, looper);
        }
    }

    public GoogleApi(Activity activity, Api<O> api, O o16, Settings settings) {
        Preconditions.checkNotNull(activity, "Null activity is not permitted.");
        Preconditions.checkNotNull(api, "Api must not be null.");
        Preconditions.checkNotNull(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = activity.getApplicationContext();
        this.mContext = applicationContext;
        this.mApi = api;
        this.zzcl = o16;
        this.zzcn = settings.zzcs;
        zzh<O> zzhVarZza = zzh.zza(api, o16);
        this.zzcm = zzhVarZza;
        this.zzco = new zzbo(this);
        GoogleApiManager googleApiManagerZzb = GoogleApiManager.zzb(applicationContext);
        this.zzcq = googleApiManagerZzb;
        this.mId = googleApiManagerZzb.zzbg();
        this.zzcp = settings.zzcr;
        zzad.zza(activity, googleApiManagerZzb, zzhVarZza);
        googleApiManagerZzb.zza((GoogleApi<?>) this);
    }

    public GoogleApiClient asGoogleApiClient() {
        return this.zzco;
    }

    public ClientSettings.Builder createClientSettingsBuilder() {
        Account account;
        GoogleSignInAccount googleSignInAccount;
        GoogleSignInAccount googleSignInAccount2;
        ClientSettings.Builder builder = new ClientSettings.Builder();
        O o16 = this.zzcl;
        if (!(o16 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccount2 = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o16).getGoogleSignInAccount()) == null) {
            O o17 = this.zzcl;
            account = o17 instanceof Api.ApiOptions.HasAccountOptions ? ((Api.ApiOptions.HasAccountOptions) o17).getAccount() : null;
        } else {
            account = googleSignInAccount2.getAccount();
        }
        ClientSettings.Builder account2 = builder.setAccount(account);
        O o18 = this.zzcl;
        return account2.addAllRequiredScopes((!(o18 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccount = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o18).getGoogleSignInAccount()) == null) ? Collections.emptySet() : googleSignInAccount.getRequestedScopes()).setRealClientClassName(this.mContext.getClass().getName()).setRealClientPackageName(this.mContext.getPackageName());
    }

    public Task<Boolean> disconnectService() {
        return this.zzcq.zzc((GoogleApi<?>) this);
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doBestEffortWrite(T t16) {
        return (T) zza(2, (int) t16);
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doRead(T t16) {
        return (T) zza(0, (int) t16);
    }

    public <A extends Api.AnyClient, T extends RegisterListenerMethod<A, ?>, U extends UnregisterListenerMethod<A, ?>> Task<Void> doRegisterEventListener(T t16, U u16) {
        Preconditions.checkNotNull(t16);
        Preconditions.checkNotNull(u16);
        Preconditions.checkNotNull(t16.getListenerKey(), "Listener has already been released.");
        Preconditions.checkNotNull(u16.getListenerKey(), "Listener has already been released.");
        Preconditions.checkArgument(t16.getListenerKey().equals(u16.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.zzcq.zza(this, (RegisterListenerMethod<Api.AnyClient, ?>) t16, (UnregisterListenerMethod<Api.AnyClient, ?>) u16);
    }

    public Task<Boolean> doUnregisterEventListener(ListenerHolder.ListenerKey<?> listenerKey) {
        Preconditions.checkNotNull(listenerKey, "Listener key cannot be null.");
        return this.zzcq.zza(this, listenerKey);
    }

    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doWrite(T t16) {
        return (T) zza(1, (int) t16);
    }

    public final Api<O> getApi() {
        return this.mApi;
    }

    public O getApiOptions() {
        return this.zzcl;
    }

    public Context getApplicationContext() {
        return this.mContext;
    }

    public final int getInstanceId() {
        return this.mId;
    }

    public Looper getLooper() {
        return this.zzcn;
    }

    public <L> ListenerHolder<L> registerListener(L l16, String str) {
        return ListenerHolders.createListenerHolder(l16, this.zzcn, str);
    }

    public Api.Client zza(Looper looper, GoogleApiManager.zza<O> zzaVar) {
        return this.mApi.zzk().buildClient(this.mContext, looper, createClientSettingsBuilder().build(), this.zzcl, zzaVar, zzaVar);
    }

    public final zzh<O> zzm() {
        return this.zzcm;
    }

    @Deprecated
    public GoogleApi(Activity activity, Api<O> api, O o16, StatusExceptionMapper statusExceptionMapper) {
        this(activity, (Api) api, (Api.ApiOptions) o16, new Settings.Builder().setMapper(statusExceptionMapper).setLooper(activity.getMainLooper()).build());
    }

    private final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zza(int i16, T t16) {
        t16.zzx();
        this.zzcq.zza(this, i16, (BaseImplementation.ApiMethodImpl<? extends Result, Api.AnyClient>) t16);
        return t16;
    }

    public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(TaskApiCall<A, TResult> taskApiCall) {
        return zza(2, taskApiCall);
    }

    public <TResult, A extends Api.AnyClient> Task<TResult> doRead(TaskApiCall<A, TResult> taskApiCall) {
        return zza(0, taskApiCall);
    }

    public <TResult, A extends Api.AnyClient> Task<TResult> doWrite(TaskApiCall<A, TResult> taskApiCall) {
        return zza(1, taskApiCall);
    }

    public GoogleApi(Context context, Api<O> api, Looper looper) {
        Preconditions.checkNotNull(context, "Null context is not permitted.");
        Preconditions.checkNotNull(api, "Api must not be null.");
        Preconditions.checkNotNull(looper, "Looper must not be null.");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mApi = api;
        this.zzcl = null;
        this.zzcn = looper;
        this.zzcm = zzh.zza(api);
        this.zzco = new zzbo(this);
        GoogleApiManager googleApiManagerZzb = GoogleApiManager.zzb(applicationContext);
        this.zzcq = googleApiManagerZzb;
        this.mId = googleApiManagerZzb.zzbg();
        this.zzcp = new ApiExceptionMapper();
    }

    public zzby zza(Context context, Handler handler) {
        return new zzby(context, handler, createClientSettingsBuilder().build());
    }

    @Deprecated
    public GoogleApi(Context context, Api<O> api, O o16, Looper looper, StatusExceptionMapper statusExceptionMapper) {
        this(context, api, o16, new Settings.Builder().setLooper(looper).setMapper(statusExceptionMapper).build());
    }

    private final <TResult, A extends Api.AnyClient> Task<TResult> zza(int i16, TaskApiCall<A, TResult> taskApiCall) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.zzcq.zza(this, i16, taskApiCall, taskCompletionSource, this.zzcp);
        return taskCompletionSource.getTask();
    }

    public GoogleApi(Context context, Api<O> api, O o16, Settings settings) {
        Preconditions.checkNotNull(context, "Null context is not permitted.");
        Preconditions.checkNotNull(api, "Api must not be null.");
        Preconditions.checkNotNull(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mApi = api;
        this.zzcl = o16;
        this.zzcn = settings.zzcs;
        this.zzcm = zzh.zza(api, o16);
        this.zzco = new zzbo(this);
        GoogleApiManager googleApiManagerZzb = GoogleApiManager.zzb(applicationContext);
        this.zzcq = googleApiManagerZzb;
        this.mId = googleApiManagerZzb.zzbg();
        this.zzcp = settings.zzcr;
        googleApiManagerZzb.zza((GoogleApi<?>) this);
    }

    @Deprecated
    public GoogleApi(Context context, Api<O> api, O o16, StatusExceptionMapper statusExceptionMapper) {
        this(context, api, o16, new Settings.Builder().setMapper(statusExceptionMapper).build());
    }
}
