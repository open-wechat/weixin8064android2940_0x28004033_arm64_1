package s5;

import org.chromium.support_lib_boundary.util.Features;

/* loaded from: classes6.dex */
public abstract class e0 {

    /* renamed from: a */
    public static final b f351877a;

    /* renamed from: b */
    public static final b f351878b;

    /* renamed from: c */
    public static final f f351879c;

    /* renamed from: d */
    public static final d f351880d;

    /* renamed from: e */
    public static final d f351881e;

    /* renamed from: f */
    public static final d f351882f;

    /* renamed from: g */
    public static final d f351883g;

    static {
        new b(Features.VISUAL_STATE_CALLBACK, Features.VISUAL_STATE_CALLBACK);
        new b(Features.OFF_SCREEN_PRERASTER, Features.OFF_SCREEN_PRERASTER);
        new e(Features.SAFE_BROWSING_ENABLE, Features.SAFE_BROWSING_ENABLE);
        new c(Features.DISABLED_ACTION_MODE_MENU_ITEMS, Features.DISABLED_ACTION_MODE_MENU_ITEMS);
        new f(Features.START_SAFE_BROWSING, Features.START_SAFE_BROWSING);
        new f(Features.SAFE_BROWSING_WHITELIST, Features.SAFE_BROWSING_WHITELIST);
        new f(Features.SAFE_BROWSING_WHITELIST, Features.SAFE_BROWSING_ALLOWLIST);
        new f(Features.SAFE_BROWSING_ALLOWLIST, Features.SAFE_BROWSING_WHITELIST);
        new f(Features.SAFE_BROWSING_ALLOWLIST, Features.SAFE_BROWSING_ALLOWLIST);
        new f(Features.SAFE_BROWSING_PRIVACY_POLICY_URL, Features.SAFE_BROWSING_PRIVACY_POLICY_URL);
        new c(Features.SERVICE_WORKER_BASIC_USAGE, Features.SERVICE_WORKER_BASIC_USAGE);
        new c(Features.SERVICE_WORKER_CACHE_MODE, Features.SERVICE_WORKER_CACHE_MODE);
        new c(Features.SERVICE_WORKER_CONTENT_ACCESS, Features.SERVICE_WORKER_CONTENT_ACCESS);
        new c(Features.SERVICE_WORKER_FILE_ACCESS, Features.SERVICE_WORKER_FILE_ACCESS);
        new c(Features.SERVICE_WORKER_BLOCK_NETWORK_LOADS, Features.SERVICE_WORKER_BLOCK_NETWORK_LOADS);
        new c(Features.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST, Features.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST);
        new b(Features.RECEIVE_WEB_RESOURCE_ERROR, Features.RECEIVE_WEB_RESOURCE_ERROR);
        new b(Features.RECEIVE_HTTP_ERROR, Features.RECEIVE_HTTP_ERROR);
        new c(Features.SHOULD_OVERRIDE_WITH_REDIRECTS, Features.SHOULD_OVERRIDE_WITH_REDIRECTS);
        new f(Features.SAFE_BROWSING_HIT, Features.SAFE_BROWSING_HIT);
        new c(Features.WEB_RESOURCE_REQUEST_IS_REDIRECT, Features.WEB_RESOURCE_REQUEST_IS_REDIRECT);
        f351877a = new b(Features.WEB_RESOURCE_ERROR_GET_DESCRIPTION, Features.WEB_RESOURCE_ERROR_GET_DESCRIPTION);
        f351878b = new b(Features.WEB_RESOURCE_ERROR_GET_CODE, Features.WEB_RESOURCE_ERROR_GET_CODE);
        new f(Features.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY, Features.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY);
        new f(Features.SAFE_BROWSING_RESPONSE_PROCEED, Features.SAFE_BROWSING_RESPONSE_PROCEED);
        f351879c = new f(Features.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL, Features.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL);
        new b(Features.WEB_MESSAGE_PORT_POST_MESSAGE, Features.WEB_MESSAGE_PORT_POST_MESSAGE);
        new b(Features.WEB_MESSAGE_PORT_CLOSE, Features.WEB_MESSAGE_PORT_CLOSE);
        new d(Features.WEB_MESSAGE_ARRAY_BUFFER, Features.WEB_MESSAGE_ARRAY_BUFFER);
        new b(Features.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK, Features.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK);
        new b(Features.CREATE_WEB_MESSAGE_CHANNEL, Features.CREATE_WEB_MESSAGE_CHANNEL);
        new b(Features.POST_WEB_MESSAGE, Features.POST_WEB_MESSAGE);
        new b(Features.WEB_MESSAGE_CALLBACK_ON_MESSAGE, Features.WEB_MESSAGE_CALLBACK_ON_MESSAGE);
        new e(Features.GET_WEB_VIEW_CLIENT, Features.GET_WEB_VIEW_CLIENT);
        new e(Features.GET_WEB_CHROME_CLIENT, Features.GET_WEB_CHROME_CLIENT);
        new h(Features.GET_WEB_VIEW_RENDERER, Features.GET_WEB_VIEW_RENDERER);
        new h(Features.WEB_VIEW_RENDERER_TERMINATE, Features.WEB_VIEW_RENDERER_TERMINATE);
        new g(Features.TRACING_CONTROLLER_BASIC_USAGE, Features.TRACING_CONTROLLER_BASIC_USAGE);
        new y("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
        new x("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
        new h(Features.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE, Features.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE);
        new c0(Features.ALGORITHMIC_DARKENING, Features.ALGORITHMIC_DARKENING);
        f351880d = new d("PROXY_OVERRIDE", Features.PROXY_OVERRIDE);
        f351881e = new d("MULTI_PROCESS", Features.MULTI_PROCESS_QUERY);
        new h(Features.FORCE_DARK, Features.FORCE_DARK);
        new d("FORCE_DARK_STRATEGY", Features.FORCE_DARK_BEHAVIOR);
        new d(Features.WEB_MESSAGE_LISTENER, Features.WEB_MESSAGE_LISTENER);
        new d("DOCUMENT_START_SCRIPT", Features.DOCUMENT_START_SCRIPT);
        f351882f = new d(Features.PROXY_OVERRIDE_REVERSE_BYPASS, Features.PROXY_OVERRIDE_REVERSE_BYPASS);
        new d(Features.GET_VARIATIONS_HEADER, Features.GET_VARIATIONS_HEADER);
        new d(Features.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY, Features.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY);
        new d(Features.GET_COOKIE_INFO, Features.GET_COOKIE_INFO);
        new d(Features.REQUESTED_WITH_HEADER_ALLOW_LIST, Features.REQUESTED_WITH_HEADER_ALLOW_LIST);
        new d(Features.USER_AGENT_METADATA, Features.USER_AGENT_METADATA);
        f351883g = new d0(Features.MULTI_PROFILE, Features.MULTI_PROFILE);
        new d("ATTRIBUTION_REGISTRATION_BEHAVIOR", Features.ATTRIBUTION_BEHAVIOR);
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }
}
